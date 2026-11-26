/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemacalificaciones;
/**
 *
 * @author Monserrath castro Hernadez 4c
 */

import java.util.Scanner;

public class SistemaCalificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaCalificaciones lista = new ListaCalificaciones();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE CALIFICACIONES EN TIEMPO REAL ===");
            System.out.println("1. Registrar nueva calificación de estudiante");
            System.out.println("2. Ver lista de calificaciones ordenada (menor a mayor)");
            System.out.println("3. Consultar estadísticas (mínima, máxima y mediana)");
            System.out.println("4. Consultar calificación por posición");
            System.out.println("5. Corregir calificación errónea");
            System.out.println("6. Eliminar calificación inválida");
            System.out.println("7. Buscar si alguien sacó una calificación específica");
            System.out.println("8. Ver total de estudiantes que ya entregaron");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la calificación recibida: ");
                    double cal = sc.nextDouble();
                    lista.insertarOrdenado(cal);
                    System.out.println("Calificación registrada y ordenada.");
                    break;

                case 2:
                    System.out.print("Calificaciones ordenadas: ");
                    lista.mostrar();
                    break;

                case 3:
                    if (lista.estaVacia()) {
                        System.out.println("No hay calificaciones registradas.");
                    } else {
                        System.out.println("Mínima: " + lista.obtenerMinima());
                        System.out.println("Mediana: " + lista.obtenerMediana());
                        System.out.println("Máxima: " + lista.obtenerMaxima());
                    }
                    break;

                case 4:
                    if (lista.estaVacia()) {
                        System.out.println("No hay calificaciones registradas.");
                    } else {
                        System.out.print("Ingresa la posición (1 a " + lista.getTamanio() + "): ");
                        int pos = sc.nextInt();
                        Double valor = lista.obtenerEnPosicion(pos - 1);
                        if (valor != null) {
                            System.out.println("Calificación en posición " + pos + ": " + valor);
                        } else {
                            System.out.println("Posición fuera de rango.");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Ingresa la calificación errónea a reemplazar: ");
                    double vieja = sc.nextDouble();
                    System.out.print("Ingresa la calificación corregida: ");
                    double nueva = sc.nextDouble();
                    if (lista.corregir(vieja, nueva)) {
                        System.out.println("Calificación corregida y reordenada.");
                    } else {
                        System.out.println("No se encontró la calificación " + vieja + ".");
                    }
                    break;

                case 6:
                    System.out.print("Ingresa la calificación inválida a eliminar: ");
                    double eliminarCal = sc.nextDouble();
                    if (lista.eliminar(eliminarCal)) {
                        System.out.println("Calificación eliminada.");
                    } else {
                        System.out.println("No se encontró esa calificación.");
                    }
                    break;

                case 7:
                    System.out.print("Ingresa la calificación a buscar: ");
                    double buscarCal = sc.nextDouble();
                    if (lista.buscar(buscarCal)) {
                        System.out.println("Sí, al menos un estudiante obtuvo " + buscarCal + ".");
                    } else {
                        System.out.println("Ningún estudiante tiene esa calificación.");
                    }
                    break;

                case 8:
                    System.out.println("Total de estudiantes que ya entregaron: " + lista.getTamanio());
                    break;

                case 0:
                    System.out.println("Cerrando sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
