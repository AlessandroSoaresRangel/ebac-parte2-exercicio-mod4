package org.example.exercicio2;

import org.junit.Assert;
import org.junit.Test;

public class FibonacciTest {

    @Test
    public void encontrarElemento_NIgualAZero() {

        long resultado = Fibonacci.encontrarElemento(0);

        Assert.assertEquals(0, resultado);
    }

    @Test
    public void encontrarElemento_NIgualAUm() {
        long resultado = Fibonacci.encontrarElemento(1);

        Assert.assertEquals(1, resultado);
    }

    @Test
    public void encontrarElemento_HappyPath() {
        long resultado = Fibonacci.encontrarElemento(10);

        Assert.assertEquals(55, resultado);
    }
}
