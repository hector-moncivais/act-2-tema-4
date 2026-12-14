package com.eddy.main;

import java.util.Scanner;

public class calculadorabasicaconmenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta;

        do {
            System.out.print("Ingresa el primer número: ");
            double num1 = sc.nextDouble();

            System.out.print("Ingresa el segundo número: ");
            double num2 = sc.nextDouble();

            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.print("Elige una opción (1-4): ");
            int opcion = sc.nextInt();

            double resultado;

            switch (opcion) {
                case 1:
                    resultado = num1 + num2;
                    System.out.println("Resultado: " + num1 + " + " + num2 + " = " + resultado);
                    break;

                case 2:
                    resultado = num1 - num2;
                    System.out.println("Resultado: " + num1 + " - " + num2 + " = " + resultado);
                    break;

                case 3:
                    resultado = num1 * num2;
                    System.out.println("Resultado: " + num1 + " * " + num2 + " = " + resultado);
                    break;

                case 4:
                    if (num2 != 0) {
                        resultado = num1 / num2;
                        System.out.println("Resultado: " + num1 + " / " + num2 + " = " + resultado);
                    } else {
                        System.out.println("Error: No se puede dividir entre 0.");
                    }
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }

            System.out.print("\n¿Deseas realizar otra operación? (s / n): ");
            respuesta = sc.next();

        } while (respuesta.equalsIgnoreCase("s"));

        System.out.println("¡Gracias por usar la calculadora! Hasta luego.");
        sc.close();
    }
}

