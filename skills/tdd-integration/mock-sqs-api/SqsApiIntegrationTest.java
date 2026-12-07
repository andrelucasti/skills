package examples.integration.sqs;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class SqsApiIntegrationTest {

    @Test
    void shouldSendTheOrderCreatedEventToSqs() {
        SqsApi sqsApi = mock(SqsApi.class);
        SqsOrderEventPublisher publisher =
                new SqsOrderEventPublisher(sqsApi, "https://sqs.example/orders");
        OrderService orderService = new OrderService(publisher);

        orderService.createOrder(
                "order-1",
                new BigDecimal("100.00"),
                "Main Street, 10");

        verify(sqsApi).sendMessage(new SendMessageRequest(
                "https://sqs.example/orders",
                "order-1|100.00|Main Street, 10"));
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

class SqsOrderEventPublisher implements OrderEventPublisher {
    private final SqsApi sqsApi;
    private final String queueUrl;

    SqsOrderEventPublisher(SqsApi sqsApi, String queueUrl) {
        this.sqsApi = sqsApi;
        this.queueUrl = queueUrl;
    }

    @Override
    public void publish(OrderCreatedEvent event) {
        String body = event.orderId()
                + "|" + event.price().toPlainString()
                + "|" + event.address();
        sqsApi.sendMessage(new SendMessageRequest(queueUrl, body));
    }
}

interface SqsApi {
    void sendMessage(SendMessageRequest request);
}

record SendMessageRequest(String queueUrl, String messageBody) {
}
