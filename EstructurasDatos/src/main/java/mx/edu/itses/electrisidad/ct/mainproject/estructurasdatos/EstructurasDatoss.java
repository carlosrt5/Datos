/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.mainproject.estructurasdatos;

/**
 *
 * @author cr430
 */
public class EstructurasDatoss {
    public static void main(String[] args) {
        // Prueba Lista
        ListaEnlazada miLista = new ListaEnlazada();
        miLista.insertarInicio(10);
        miLista.insertarFinal(20);
        miLista.insertarInicio(5);
        System.out.println(" Lista Enlazada ");
        miLista.recorrer(); 

        // Prueba Pila
        Pila miPila = new Pila();
        miPila.push(1);
        miPila.push(2);
        miPila.push(3);
        System.out.println("\n Pila (LIFO) ");
        System.out.println("Pop: " + miPila.pop()); // Sale el 3

        // Prueba Cola
        Cola miCola = new Cola();
        miCola.enqueue(100);
        miCola.enqueue(200);
        System.out.println("\n Cola (FIFO) ");
        System.out.println("Dequeue: " + miCola.dequeue()); // Sale el 100
    }
}
