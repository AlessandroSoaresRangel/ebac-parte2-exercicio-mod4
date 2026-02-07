package org.example.exercicio1;

public class Calculadora {

    /**
     * soma a com b
     * @return valor somado
     */
    public static int soma(int a, int b) {
        return a + b;
    }

    /**
     * subtrai a por b
     * @return valor subtraido
     */
    public static int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * multiplica a por b
     * @return valor multiplicado
     */

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    private static boolean isDivididoPorZero(int b) {
        return b == 0;
    }

    /**
     * divide a por b se b for 0 lança uma ArithimeticException
     * @param a dividendo
     * @param b divisor
     * @return valor dividido
     */

    public static int dividir (int a, int b){

        if (isDivididoPorZero(b)) {
            throw new ArithmeticException("Não é possivel dividir qualquer número por zero");
        }
        return a / b;
    }

}
