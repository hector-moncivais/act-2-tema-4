package com.eddy.maim;

import java.util.Scanner;

public class contarletrasaenunapalabra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una palabra: ");
        String palabra = scanner.nextLine();

        int contador = 0;

        // Recorre cada letra de la palabra
        for (char letra : palabra.toCharArray()) {
            if (letra == 'a' || letra == 'A') {
                contador++;
            }
        }

        System.out.println("La letra 'a' aparece " + contador
                + " veces en la palabra \"" + palabra + "\".");

        scanner.close();
    }
}

