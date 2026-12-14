package com.eddy.main;

import java.util.Scanner;

public class calcularlamedidadenumerospositivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double numero;
        double suma = 0;
        int contador = 0;

        System.out.println("Ingresa números positivos uno por uno.");
        System.out.println("Para terminar, ingresa un número negativo.");

        do {
            System.out.print("Ingresa un número: ");
            numero = sc.nextDouble();

            if (numero >= 0) {
                suma = suma + numero;
                contador++;
            }

        } while (numero >= 0);

        if (contador > 0) {
            double media = suma / contador;
            System.out.println("Ingresaste " + contador + " número(s) positivo(s).");
            System.out.println("La suma es: " + suma);
            System.out.println("La media es: " + media);
        } else {
            System.out.println("No ingresaste ningún número positivo.");
        }

        sc.close();
    }
}

