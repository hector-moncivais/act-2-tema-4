package com.eddy.main;

import java.util.Scanner;

public class contadordenumerosinpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo: ");
        int numero = sc.nextInt();

        int i = 1;

        System.out.println("Números impares desde 1 hasta " + numero + ":");

        do {
            // Si el número es impar, lo imprimimos
            if (i % 2 != 0) {
                System.out.println(i);
            }
            i++;

        } while (i <= numero);

        sc.close();
    }
}


