package com.eddy.main;

import java.util.Scanner;

public class contadordedigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número entero: ");
        int numero = sc.nextInt();

        // Trabajamos con el valor absoluto para que no afecte el signo negativo
        long numeroAbsoluto = Math.abs((long) numero);
        int contador = 0;

        // Caso especial: si el número es 0, tiene 1 dígito
        if (numeroAbsoluto == 0) {
            contador = 1;
        } else {
            while (numeroAbsoluto > 0) {
                numeroAbsoluto = numeroAbsoluto / 10;
                contador++;
            }
        }

        System.out.println("El número " + numero + " tiene " + contador + " dígito(s).");

        sc.close();
    }
}

