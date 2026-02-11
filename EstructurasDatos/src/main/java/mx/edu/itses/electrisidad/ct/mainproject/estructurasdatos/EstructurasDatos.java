/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electrisidad.ct.mainproject.estructurasdatos;

/**
 *
 * @author cr430
 */

class Nodo {
    int dato;
    Nodo siguiente; 

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null; // Inicialmente no apunta a nada
    }
}


class ListaEnlazada {
    private Nodo cabeza; // Puntero al primer elemento

   
    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    /**
     * Inserción al Final: O(n)
     * Lógica: Debemos recorrer la lista hasta que el puntero 'siguiente' sea null.
     */
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) { // Recorrido hasta el último
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }

    /**
     * Eliminación: O(n)
     * Lógica: Se busca el valor y se "puentea" el nodo anterior con el siguiente.
     */
    public void eliminar(int dato) {
        if (cabeza == null) return;

        // Caso especial: si el dato está en la cabeza
        if (cabeza.dato == dato) {
            cabeza = cabeza.siguiente;
            return;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.dato != dato) {
            actual = actual.siguiente;
        }

        // Si lo encontramos, saltamos el nodo (el Garbage Collector hará el resto)
        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
        }
    }

    public void recorrer() {
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print("[" + actual.dato + "] -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
}


class Pila {
    private Nodo tope; // Puntero al último elemento insertado

    /**
     * Push: O(1)
     * Agrega un elemento arriba del tope actual.
     */
    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    /**
     * Pop: O(1)
     * Remueve y retorna el elemento del tope.
     */
    public int pop() {
        if (tope == null) throw new RuntimeException("Pila vacía");
        int valor = tope.dato;
        tope = tope.siguiente; // El tope ahora es el nodo de abajo
        return valor;
    }

    /**
     * Peek: O(1)
     * Solo lee el valor del tope sin modificar la estructura.
     */
    public int peek() {
        if (tope == null) return -1;
        return tope.dato;
    }
}


class Cola {
    private Nodo frente; // Donde se extrae
    private Nodo fin;    // Donde se inserta

    /**
     * Enqueue: O(1)
     * Inserta al final usando la referencia 'fin' para evitar el recorrido O(n).
     */
    public void enqueue(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (fin == null) {
            frente = fin = nuevo;
            return;
        }
        fin.siguiente = nuevo;
        fin = nuevo;
    }

    /**
     * Dequeue: O(1)
     * Extrae del frente, moviendo la referencia al siguiente.
     */
    public int dequeue() {
        if (frente == null) throw new RuntimeException("Cola vacía");
        int valor = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null; // Si la cola queda vacía
        return valor;
    }

    public int front() {
        return (frente != null) ? frente.dato : -1;
    }
}