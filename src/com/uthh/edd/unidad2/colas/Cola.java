/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * Clase que permite trabajar con una cola de elementos.
 * El primer elemento que entra es el primero en salir.
 *
 * @author Lenovo_PC
 */
public class Cola {
    
    private NodoCola frente;
    private NodoCola final_;
    private int tamanio = 0;
    
    /**
     * Constructor de la clase Cola.
     * Inicializa la cola sin elementos.
     */
    public Cola(){
    
        tamanio= 0;
        frente= null;
        final_ = null;
    }
    
    /**
     * Comprueba si la cola está vacía.
     * false en caso contrario.
     *
     * @return true si está vacía, false si tiene elementos.
     */
    public boolean estaVacia() {
        if(frente==null){
            return true;
        }else{
            return false;
        }
       
    }
    
    /**
     * Agrega un nuevo elemento al final de la cola.
     *
     * @param valor Número que se desea agregar.
     */
    public void enqueue(int valor) {
        
        NodoCola nuevo = new NodoCola(valor);
        if (estaVacia()) {
            frente= nuevo;// primer elemento: es a la vez frente y final
        } else {
            final_.setSiguiente(nuevo);  // El nuevo nodo se agrega después del último elemento.
        }
        // El nuevo nodo se convierte en el último.
        final_ = nuevo;
        tamanio++;
    }

    
    /**
     * Elimina el primer elemento de la cola.
     *
     * @return Número que se eliminó.
     * @throws IllegalStateException Si la cola está vacía.
     */
    public int dequeue() {
        
        if (estaVacia()) {
            
            throw new IllegalStateException("La cola está vacía");
        }
        
        int valor = frente.getDato();
        frente = frente.getSiguiente();   // el segundo elemento pasa a ser el nuevo frente
        if (frente == null) {
            final_ = null;         // Si no quedan elementos, la cola queda vacía.
        }
        tamanio--;
        return valor;
    }
    
    /**
     * Consulta el primer elemento sin eliminarlo.
     *
     * @return Número que está al frente.
     */
    public int  peek() {
        
        if (estaVacia()) {
            
            throw new IllegalStateException("La cola está vacía");
        }
        
        return frente.getDato();
    }
    
    /**
     * Devuelve la cantidad de elementos de la cola.
     *
     * @return Tamaño de la cola.
     */
    public int getTamanio() {
        
        return tamanio;
    }
    
    /**
     * Representa la cola como una cadena de texto,
     * mostrando sus elementos desde el frente hasta el último nodo.
     * 
     * @return Texto con los elementos desde el frente hasta el final.
     */
    @Override
    public String toString() {
        String res = "frente -> ";
        NodoCola aux = frente;
        while (aux != null) {
            res = res + "[" + aux.getDato() + "] -> ";
            aux = aux.getSiguiente();
        }
        return res + "null";
    }

}
