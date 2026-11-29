/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * Clase que representa un nodo individual dentro de una estructura de Cola.
 * Almacena un dato entero y la referencia al siguiente nodo.
 * 
 * @author Juan Nicacio
 */
public class NodoCola {
    
    private int dato;
    private NodoCola siguiente;
    
    
    /**
     * Constructor que inicializa el nodo con un dato y sin siguiente nodo.
     *
     * @param dato Valor entero que almacenará el nodo.
     */
    public  NodoCola (int dato){
        
        this.dato = dato;
        this.siguiente= null;
    }
    
    
    /**
     * Constructor que inicializa el nodo con un dato y una referencia al siguiente.
     *
     * @param x Valor entero que almacenará el nodo.
     * @param sig Referencia al siguiente nodo en la cola.
     */
    public NodoCola(int x, NodoCola sig){
        
        dato = x;
        siguiente = sig;
        
    }
    
    /**
     * Obtiene el dato almacenado en el nodo.
     *
     * @return Dato entero del nodo.
     */
    public int getDato() {
        return dato;
    }

    /**
     * Modifica el dato almacenado en el nodo.
     *
     * @param dato Nuevo valor que se guardará en el nodo.
     */
    public void setDato(int dato) {
        this.dato = dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo.
     *
     * @return Siguiente nodo de la cola.
     */
    public NodoCola getSiguiente() {
        return siguiente;
    }

    /**
     * Modifica la referencia al siguiente nodo.
     *
     * @param siguiente Nodo que quedará conectado después del actual.
     */
    public void setSiguiente(NodoCola siguiente) {
        this.siguiente = siguiente;
    }
    
    
}
