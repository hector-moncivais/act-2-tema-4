package com.eddy.main;

import java.util.Random;
import java.util.Scanner;

public class adivinarelnumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Genera un número aleatorio entre 1 y 100
        int numeroSecreto = random.nextInt(100) + 1;
        int intento;
        int intentos = 0;

        System.out.println("He pensado un número entre 1 y 100. ¡Adivínalo!");

        do {
            System.out.print("Ingresa tu número: ");
            intento = sc.nextInt();
            intentos++;

            if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo. Intenta con un número mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("Demasiado alto. Intenta con un número menor.");
            } else {
                System.out.println("¡Correcto! El número era " + numeroSecreto);
                System.out.println("Lo adivinaste en " + intentos + " intento(s).");
            }

        } while (intento != numeroSecreto);

        sc.close();
    }
}
