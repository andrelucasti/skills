package examples.integration.database;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class MemoryDatabaseIntegrationTest {

    @Test
    void shouldCreateAndLoadAnOrderFromTheMemoryDatabase() {
        MemoryOrderDatabase database = new MemoryOrderDatabase(10);
        OrderRepository repository = new OrderRepository(database);
        OrderService orderService = new OrderService(repository);

        Order created = orderService.createOrder(
                "order-1",
                new BigDecimal("100.00"),
                "Main Street, 10");
        Order loaded = repository.findById("order-1");

        assertEquals(created, loaded);
    }
}

// Tipos de produção colocados no mesmo arquivo apenas para manter o exemplo compacto.
// Em um projeto real, o teste deve importá-los a partir do código de produção.
class OrderService {
    private final OrderRepository repository;

    OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    Order createOrder(String id, BigDecimal price, String address) {
        Order order = new Order(id, price, address);
        repository.save(order);
        return order;
    }
}

class OrderRepository {
    private final OrderDatabase database;

    OrderRepository(OrderDatabase database) {
        this.database = database;
    }

    void save(Order order) {
        database.insert(order);
    }

    Order findById(String id) {
        return database.findById(id);
    }
}

record Order(String id, BigDecimal price, String address) {
}

interface OrderDatabase {
    void insert(Order order);

    Order findById(String id);
}

// Fake de suporte ao teste: implementação funcional, em memória e não produtiva.
class MemoryOrderDatabase implements OrderDatabase {
    private final Order[] rows;
    private int size;

    MemoryOrderDatabase(int capacity) {
        this.rows = new Order[capacity];
    }

    @Override
    public void insert(Order order) {
        rows[size++] = order;
    }

    @Override
    public Order findById(String id) {
        for (int index = 0; index < size; index++) {
            if (rows[index].id().equals(id)) {
                return rows[index];
            }
        }
        return null;
    }
}
