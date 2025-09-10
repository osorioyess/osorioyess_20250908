/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package osorioespinoza_20250908;

/**
 *
 */

import java.util.Scanner;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   
    int cantidadElementos = 5;
        int[] numerosIngresados = new int[cantidadElementos];

        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor ingrese " + cantidadElementos + " números enteros de manera desordenada:");

        for (int i = 0; i < numerosIngresados.length; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            numerosIngresados[i] = scanner.nextInt();
        }

        // Mostrar números en el orden ingresado
        System.out.println("\nNumeros ingresados en el orden dado:");
        for (int num : numerosIngresados) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Ordenar usando burbuja
        int[] numerosOrdenados = ordenarBurbuja(numerosIngresados);

        // Mostrar números ordenados
        System.out.println("\nNumeros ordenados de menor a mayor:");
        for (int num : numerosOrdenados) {
            System.out.print(num + " ");
        }

        scanner.close();
    }

    // Método para ordenar usando burbuja
    public static int[] ordenarBurbuja(int[] arreglo) {
        int[] copia = arreglo.clone();
        int n = copia.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (copia[j] > copia[j + 1]) {
                    // Intercambio
                    int temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }
        return copia;
    }
}
