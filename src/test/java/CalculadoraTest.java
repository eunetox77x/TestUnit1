import org.example.Calculadora;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {
    private Calculadora calculadora;

    @BeforeEach
    public void setUp(){
        calculadora = new Calculadora();
        System.out.println("Antes de cada teste...");
    }

    @Test
    public void devesomarDoisvalores(){
        double valorA = 10;
        double valorB = 20;

        double resultado = calculadora.somar(valorA, valorB);

        Assertions.assertEquals(30, resultado);

    }
    @Test
    public void deveDiminuir(){
        double valorA = 10;
        double valorB = 20;


        double resultadodiminuir = calculadora.diminuir(valorA, valorB);


        Assertions.assertEquals(10, resultadodiminuir);

    }
    @Test
    public void deveDividir(){
        double valorA = 10;
        double valorB = 20;


        double resultadodividir = calculadora.dividir(valorA, valorB);

        Assertions.assertEquals(-10, resultadodividir);

    }
    @Test
    public void deveMultiplicar(){
        double valorA = 10;
        double valorB = 20;


        double resultadomultiplicar = calculadora.multiplicar(valorA, valorB);

        Assertions.assertEquals(300, resultadomultiplicar);

    }
}
