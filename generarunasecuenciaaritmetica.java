package com.eddy.main;

import java.util.Scanner;

public class generarunasecuenciaaritmetica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        int primero = sc.nextInt();

        System.out.print("Ingresa la diferencia: ");
        int diferencia = sc.nextInt();

        System.out.print("Ingresa el número máximo: ");
        int maximo = sc.nextInt();

        int actual = primero;

        System.out.println("Secuencia aritmética:");

        do {
            System.out.println(actual);
            actual = actual + diferencia;

        } while (actual <= maximo);

        sc.close();
    }
}

