package org.example.exercicio1;

import org.junit.Assert;
import org.junit.Test;

public class CalculadoraTest {

    @Test
    public void soma_HappyPath() {
        int resultado = Calculadora.soma(2, 2);
        Assert.assertEquals(4, resultado);
    }

    @Test
    public void subitrair_HappyPath() {
        int resultado = Calculadora.subtrair(2, 1);

        Assert.assertEquals(1, resultado);
    }

    @Test
    public void multiplicar_HappyPath() {
        int resultado = Calculadora.multiplicar(2, 2);

        Assert.assertEquals(4, resultado);
    }

    @Test
    public void dividir_HappyPath() {
        int resultado = Calculadora.dividir(4, 2);

        Assert.assertEquals(2, resultado);
    }

    @Test
    public void dividir_divisaoPorZero() {
        Assert.assertThrows(ArithmeticException.class, ()->Calculadora.dividir(4, 0));
    }
}
