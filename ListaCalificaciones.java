/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemacalificaciones;
/**
 *
 * @author Monserrath castro Hernadez 4c
 */

public class ListaCalificaciones {
    private Nodo cabeza;
    private int tamanio;

    public ListaCalificaciones() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void insertarOrdenado(double calificacion) {
        Nodo nuevoNodo = new Nodo(calificacion);

        if (estaVacia() || calificacion <= cabeza.getCalificacion()) {
            nuevoNodo.setSiguiente(cabeza);
            cabeza = nuevoNodo;
            tamanio++;
            return;
        }

        Nodo actual = cabeza;
        while (actual.getSiguiente() != null && actual.getSiguiente().getCalificacion() < calificacion) {
            actual = actual.getSiguiente();
        }

        nuevoNodo.setSiguiente(actual.getSiguiente());
        actual.setSiguiente(nuevoNodo);
        tamanio++;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("Aún no hay calificaciones registradas.");
            return;
        }
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.getCalificacion());
            if (actual.getSiguiente() != null) {
                System.out.print(" -> ");
            }
            actual = actual.getSiguiente();
        }
        System.out.println();
    }

    public Double obtenerEnPosicion(int posicion) {
        if (estaVacia() || posicion < 0 || posicion >= tamanio) {
            return null;
        }
        Nodo actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getCalificacion();
    }

    public Double obtenerMinima() {
        return estaVacia() ? null : cabeza.getCalificacion();
    }

    public Double obtenerMaxima() {
        if (estaVacia()) {
            return null;
        }
        Nodo actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        return actual.getCalificacion();
    }

    public Double obtenerMediana() {
        if (estaVacia()) {
            return null;
        }
        if (tamanio % 2 == 1) {
            return obtenerEnPosicion(tamanio / 2);
        } else {
            double centro1 = obtenerEnPosicion((tamanio / 2) - 1);
            double centro2 = obtenerEnPosicion(tamanio / 2);
            return (centro1 + centro2) / 2.0;
        }
    }

    public boolean eliminar(double calificacion) {
        if (estaVacia()) {
            return false;
        }

        if (cabeza.getCalificacion() == calificacion) {
            cabeza = cabeza.getSiguiente();
            tamanio--;
            return true;
        }

        Nodo actual = cabeza;
        while (actual.getSiguiente() != null && actual.getSiguiente().getCalificacion() != calificacion) {
            actual = actual.getSiguiente();
        }

        if (actual.getSiguiente() != null) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            tamanio--;
            return true;
        }

        return false;
    }

    public boolean corregir(double calificacionErronea, double calificacionNueva) {
        if (eliminar(calificacionErronea)) {
            insertarOrdenado(calificacionNueva);
            return true;
        }
        return false;
    }

    public boolean buscar(double calificacion) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.getCalificacion() == calificacion) {
                return true;
            }
            if (actual.getCalificacion() > calificacion) {
                return false;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }
}
