/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author Lenovo_PC
 */
import java.util.Scanner;

/**
 * Clase principal para realizar pruebas de la estructura Cola.
 *
 * @author Lenovo_PC
 */
public class ColaMain {
    
    
    /**
     * Método principal que ejecuta el menú de operaciones de la cola.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Cola cola = new Cola();

        int opcion;
        int valor;

        do {

            System.out.println("\n===== MENU DE COLA =====");
            System.out.println("1. Enqueue (Agregar elemento)");
            System.out.println("2. Dequeue (Eliminar elemento)");
            System.out.println("3. Peek (Consultar frente)");
            System.out.println("4. Verificar si esta vacia");
            System.out.println("5. Consultar tamanio");
            System.out.println("6. Mostrar cola completa");
            System.out.println("7. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingresa el valor a insertar: ");
                    valor = teclado.nextInt();

                    cola.enqueue(valor);

                    System.out.println("Elemento insertado correctamente.");
                    break;

                case 2:
                    try {
                        valor = cola.dequeue();
                        System.out.println("Elemento eliminado: " + valor);
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        valor = cola.peek();
                        System.out.println("Elemento al frente: " + valor);
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    if (cola.estaVacia()) {
                        System.out.println("La cola esta vacia.");
                    } else {
                        System.out.println("La cola contiene elementos.");
                    }
                    break;

                case 5:
                    System.out.println("Tamanio de la cola: " + cola.getTamanio());
                    break;

                case 6:
                    System.out.println("Contenido de la cola:");
                    System.out.println(cola);
                    break;

                case 7:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta nuevamente.");
                    break;
            }

        } while (opcion != 7);

        teclado.close();
    }
}