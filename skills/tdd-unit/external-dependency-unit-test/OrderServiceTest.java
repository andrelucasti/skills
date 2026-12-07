package examples.unit.external;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class OrderServiceTest {

    @Test
    void shouldPublishEventWhenCreatingOrder() {
        OrderEventPublisher publisher = mock(OrderEventPublisher.class);
        OrderService orderService = new OrderService(publisher);

        Order order = orderService.createOrder(
                new BigDecimal("100.00"),
                "Main Street, 10");

        verify(publisher).publish(order);
    }
}

// Tipos de produção colocados no mesmo arquivo apenas para manter o exemplo compacto.
// Em um projeto real, o teste deve importá-los a partir do código de produção.
class OrderService {
    private final OrderEventPublisher publisher;

    OrderService(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    Order createOrder(BigDecimal price, String address) {
        Order order = new Order(price, address);
        publisher.publish(order);
        return order;
    }
}

record Order(BigDecimal price, String address) {
}

interface OrderEventPublisher {
    void publish(Order order);
}
