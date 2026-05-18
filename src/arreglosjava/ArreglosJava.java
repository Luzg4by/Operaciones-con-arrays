/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;

public class ArreglosJava {

    public static void main(String[] args) {
        
        // Declarar el escáner para leer datos del usuario
        Scanner teclado = new Scanner(System.in);
        
        // Declaración de los arreglos con tamaño de 5 elementos
        int[] arreglo1 = new int[5];
        int[] arreglo2 = new int[5];
        int[] suma = new int[5];
        int[] resta = new int[5];
        int[] multiplicar = new int[5];
        
        // Llenar el primer arreglo
        System.out.println("Primer arreglo");
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.print("Ingresa el valor " + i + ": ");
            arreglo1[i] = teclado.nextInt();
        }
        
        // Llenar el segundo arreglo
        System.out.println("Segundo arreglo");
        for (int i = 0; i < arreglo2.length; i++) {
            System.out.print("Ingresa el valor " + i + ": ");
            arreglo2[i] = teclado.nextInt();
        }
        
        // Operaciones con arreglos (Suma, Resta y Multiplicación)
        for (int i = 0; i < arreglo1.length; i++) {
            suma[i] = arreglo1[i] + arreglo2[i];
            resta[i] = arreglo1[i] - arreglo2[i];
            multiplicar[i] = arreglo1[i] * arreglo2[i];
        }
        
        // Recorrido e impresión de resultados
        System.out.println("\nResultados:");
        
        System.out.println("Primer arreglo:");
        mostrarArreglo(arreglo1);
        
        System.out.println("Segundo arreglo:");
        mostrarArreglo(arreglo2);
        
        System.out.println("Suma arreglo:");
        mostrarArreglo(suma);
        
        System.out.println("Resta arreglo:");
        mostrarArreglo(resta);
        
        System.out.println("Multiplicación arreglo:");
        mostrarArreglo(multiplicar);
        
        // Cerrar el stream del teclado
        teclado.close();
    }
    
    // Método para recorrer y mostrar el arreglo
    public static void mostrarArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("[" + arreglo[i] + "] ");
        }
        System.out.println(); // Salto de línea al terminar de imprimir el arreglo
    }
}
