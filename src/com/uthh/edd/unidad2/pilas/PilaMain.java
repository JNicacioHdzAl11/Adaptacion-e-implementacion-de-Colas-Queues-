/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * @author Lenovo_PC
 */

import java.util.Scanner;

public class PilaMain {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Pila pila = new Pila();

        int opcion;
        int valor;

        do {

            System.out.println("\n===== MENU DE PILA =====");
            System.out.println("1. Push (Apilar elemento)");
            System.out.println("2. Pop (Desapilar elemento)");
            System.out.println("3. Peek (Consultar cima)");
            System.out.println("4. Verificar si esta vacia");
            System.out.println("5. Consultar tamanio");
            System.out.println("6. Mostrar pila completa");
            System.out.println("7. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingresa el valor a insertar: ");
                    valor = teclado.nextInt();

                    pila.push(valor);

                    System.out.println("Elemento insertado correctamente.");
                    break;

                case 2:
                    try {
                        valor = pila.pop();
                        System.out.println("Elemento eliminado: " + valor);
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        valor = pila.peek();
                        System.out.println("Elemento en la cima: " + valor);
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    if (pila.estaVacia()) {
                        System.out.println("La pila esta vacia.");
                    } else {
                        System.out.println("La pila contiene elementos.");
                    }
                    break;

                case 5:
                    System.out.println("Tamanio de la pila: " + pila.getTamanio());
                    break;

                case 6:
                    System.out.println("Contenido de la pila:");
                    System.out.println(pila);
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
