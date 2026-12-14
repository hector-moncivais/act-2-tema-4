package com.eddy.main;

import java.util.Scanner;

public class generarsecuenciadecuadrados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo: ");
        int numero = sc.nextInt();

        int i = 1;

        System.out.println("Cuadrados desde 1 hasta " + numero + ":");

        do {
            int cuadrado = i * i;
            System.out.println(i + " ^ 2 = " + cuadrado);
            i++;

        } while (i <= numero);

        sc.close();
    }
}

