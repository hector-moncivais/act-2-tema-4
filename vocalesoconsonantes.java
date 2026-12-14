package com.eddy.main;

import java.util.Scanner;

public class vocalesoconsonantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char letra;

        System.out.println("Ingresa letras una por una.");
        System.out.println("El programa terminará cuando ingreses un espacio.");

        do {
            System.out.print("Ingresa una letra: ");
            String entrada = sc.nextLine();

            // Si el usuario solo presiona Enter sin escribir nada, lo volvemos a pedir
            if (entrada.length() == 0) {
                continue;
            }

            letra = entrada.charAt(0);

            // Si es espacio, termina el programa
            if (letra == ' ') {
                System.out.println("Ingresaste un espacio. Programa terminado.");
                break;
            }

            // Convertimos a minúscula para no tener problema con mayúsculas
            char letraMinuscula = Character.toLowerCase(letra);

            // Verificamos si es letra
            if (letraMinuscula >= 'a' && letraMinuscula <= 'z') {
                if (letraMinuscula == 'a' || letraMinuscula == 'e' || letraMinuscula == 'i' || letraMinuscula == 'o' || letraMinuscula == 'u') {
                    System.out.println("'" + letra + "' es una VOCAL.");
                } else {
                    System.out.println("'" + letra + "' es una CONSONANTE.");
                }
            } else {
                System.out.println("'" + letra + "' no es una letra. Intenta de nuevo.");
            }

        } while (true);

        sc.close();
    }
}

