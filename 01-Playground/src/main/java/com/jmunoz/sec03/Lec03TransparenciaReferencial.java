package com.jmunoz.sec03;

public class Lec03TransparenciaReferencial {

    static void main() {
        int resultado1 = triple(3) + 2;

        // La transparencia referencial indica que podemos sustituir triple(3) + 2 por esto
        int resultado2 = 9 + 2;
        // ... O por esto
        int resultado3= 11;
        // Ya que sabemos que triple(3) + 2 siempre es 11.
        // Esto está asociado a la función pura.

        System.out.println("Resultado 1: " + resultado1);
        System.out.println("Resultado 2: " + resultado2);
    }

    public static int triple(int x) {
        return x * 3;
    }
}
