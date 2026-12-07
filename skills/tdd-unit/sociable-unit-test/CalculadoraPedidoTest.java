package examples.unit.sociable;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CalculadoraPedidoTest {

    @Test
    void deveCalcularTotalComDesconto() {
        PoliticaDeDesconto politicaReal = new PoliticaDeDesconto();
        CalculadoraPedido calculadora = new CalculadoraPedido(politicaReal);

        BigDecimal total = calculadora.calcular(new BigDecimal("100.00"));

        assertEquals(new BigDecimal("90.00"), total);
    }
}

// Tipos de produção colocados no mesmo arquivo apenas para manter o exemplo compacto.
// Em um projeto real, o teste deve importá-los a partir do código de produção.
class CalculadoraPedido {
    private final PoliticaDeDesconto politicaDeDesconto;

    CalculadoraPedido(PoliticaDeDesconto politicaDeDesconto) {
        this.politicaDeDesconto = politicaDeDesconto;
    }

    BigDecimal calcular(BigDecimal valor) {
        return valor.subtract(politicaDeDesconto.calcular(valor));
    }
}

class PoliticaDeDesconto {
    BigDecimal calcular(BigDecimal valor) {
        return valor.divide(BigDecimal.TEN);
    }
}
