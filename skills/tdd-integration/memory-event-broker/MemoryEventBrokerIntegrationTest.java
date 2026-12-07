package examples.integration.broker;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import org.junit.jupiter.api.Test;

class MemoryEventBrokerIntegrationTest {

    @Test
    void shouldPublishAnOrderCreatedEventToTheMemoryBroker() {
        Queue<OrderCreatedEvent> queue = new ArrayBlockingQueue<>(10);
        MemoryEventBroker broker = new MemoryEventBroker(queue);
        OrderService orderService = new OrderService(broker);

        orderService.createOrder(
                "order-1",
                new BigDecimal("100.00"),
                "Main Street, 10");

        assertEquals(
                new OrderCreatedEvent(
                        "order-1",
                        new BigDecimal("100.00"),
                        "Main Street, 10"),
                broker.nextEvent());
    }
}

// Tipos de produção colocados no mesmo arquivo apenas para manter o exemplo compacto.
// Em um projeto real, o teste deve importá-los a partir do código de produção.
class OrderService {
    private final OrderEventPublisher publisher;

    OrderService(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    void createOrder(String id, BigDecimal price, String address) {
        publisher.publish(new OrderCreatedEvent(id, price, address));
    }
}

interface OrderEventPublisher {
    void publish(OrderCreatedEvent event);
}

record OrderCreatedEvent(String orderId, BigDecimal price, String address) {
}

// Fake de suporte ao teste: broker FIFO em memória.
class MemoryEventBroker implements OrderEventPublisher {
    private final Queue<OrderCreatedEvent> queue;

    MemoryEventBroker(Queue<OrderCreatedEvent> queue) {
        this.queue = queue;
    }

    @Override
    public void publish(OrderCreatedEvent event) {
        queue.add(event);
    }

    OrderCreatedEvent nextEvent() {
        return queue.poll();
    }
}
