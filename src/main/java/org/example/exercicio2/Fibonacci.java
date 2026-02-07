package org.example.exercicio2;

import java.util.Arrays;

public class Fibonacci {
    private static final int MAX_ELEMENTS = 1000;
    private static final long[] numbers = new long[MAX_ELEMENTS];

    private Fibonacci() {

    }

    private static boolean isIndexEqualOrLessThanOne(int n) {
        return n <= 1;
    }


    /**
     * zera o array da sequecia de fibonacci e
     * chama a função fibonacciCalculation
     * @param n numero do indice
     * @return long
     */
    public static long encontrarElemento(int n) {
        Arrays.fill(numbers, -1);

        return fibonacciCalculation(n);
    }

    private static boolean isArrayPositionEmpty(long posicao) {
        return posicao == -1;
    }

    /**
     Enconta o elemento da sequência de fibonacci referente ao indice
     por exempo se vc buscar o indice 0 retornara 0 ja que é o primeiro
     valor se buscar 10 ele ira pegar o decimo valor da sequencia de fibonacci
     ou seja 55

     @param n numero do indice
     @return long
     **/
    private static long fibonacciCalculation(int n) {

        if (isArrayPositionEmpty(numbers[n])) {

            if(isIndexEqualOrLessThanOne(n)) {
                numbers[n] = n;
            }else {
                numbers[n] = fibonacciCalculation(n - 1) + fibonacciCalculation(n - 2);
            }
        }

        return numbers[n];
    }


}