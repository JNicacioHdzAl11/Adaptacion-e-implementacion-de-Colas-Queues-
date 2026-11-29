/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * Clase que implementa una estructura de datos tipo Pila (Stack).
 * Utiliza nodos enlazados para almacenar los elementos.
 *
 * La pila trabaja bajo el principio LIFO:
 * (Last In, First Out), es decir, el último elemento
 * en entrar es el primero en salir-
 * @author Lenovo_PC
 */
public class Pila {
    
    private NodoPila tope;
    private int tamanio = 0;
   
    /**
     * Comprueba si la pila está vacía.
     *
     * @return true si la pila no contiene elementos,
     *         false en caso contrario.
     */
    public boolean estaVacia() {
        if(tope==null){
            return true;
        }else{
            return false;
        }
       
    }
    
    /**
     * Constructor de la clase Pila.
     * Inicializa la pila sin elementos.
     */
    public Pila(){
        
        tope =  null;
        tamanio=0;
  
    }
    
    /**
     * Inserta un nuevo elemento en la parte superior de la pila.
     *
     * @param valor Dato entero que se desea insertar.
     */
    public void push (int valor){
        
        NodoPila nuevo = new NodoPila(valor);
        // El nuevo nodo apunta al antiguo elemento superior
        nuevo.setSiguiente(tope);
        
        // El nuevo nodo se convierte en el tope.
        tope = nuevo;
        tamanio++;
        
    }
    
    /**
     * Elimina y devuelve el elemento que se encuentra
     * en la parte superior de la pila.
     *
     * @return Valor del elemento eliminado.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public int   pop (){
        if(estaVacia()){
            throw new IllegalStateException("La pila está vacía");
        }
        int valor  = tope.getDato() ;
        tope = tope.getSiguiente();
        tamanio--;
        return valor;
        
    }
    
    /**
     * Consulta el elemento que se encuentra en el tope
     * sin eliminarlo de la pila.
     *
     * @return Valor del elemento superior.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public int peek(){
        
        if(estaVacia()){
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }
    
    /**
     * Obtiene la cantidad de elementos almacenados en la pila.
     *
     * @return Número de elementos de la pila.
     */
    public int getTamanio(){
    
        return tamanio;
    }
    
    /**
     * Representa la pila como una cadena de texto,
     * mostrando sus elementos desde el tope hasta el último nodo.
     *
     * @return Cadena con los elementos de la pila.
     */
    @Override
    public String toString() {
        String res = "tope -> ";
        NodoPila aux = tope;
        while (aux != null) {
            res = res + "[" + aux.getDato() + "] -> ";
            aux = aux.getSiguiente();
        }
        return res + "null";
    }
   
}
