/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author jeron
 */


import java.util.Scanner;
import Modelo.modelo;

public class vista {

    Scanner sc = new Scanner(System.in);

    public int pedirCantidadEstudiantes() {
        System.out.println("Ingrese la cantidad de estudiantes:");
        return sc.nextInt();
    }

    public int pedirCodigo() {
        System.out.println("Ingrese el código del estudiante (mayor a 21000):");
        return sc.nextInt();
    }

    public String pedirNombre() {
        System.out.println("Ingrese el nombre del estudiante:");
        sc.nextLine(); // limpiar buffer
        return sc.nextLine();
    }

    public double pedirNotaDesarrollo() {
        System.out.println("Ingrese la nota de Desarrollo:");
        return sc.nextDouble();
    }

    public double pedirNotaMatematica() {
        System.out.println("Ingrese la nota de Matemática:");
        return sc.nextDouble();
    }

    public void mostrarEstudiantes(modelo[] estudiantes) {

        System.out.println("\n===== RESULTADOS =====");

        for (modelo est : estudiantes) {

            System.out.println("----------------------------");
            System.out.println("Código: " + est.getCodigo());
            System.out.println("Nombre: " + est.getNombre());
            System.out.println("Nota Desarrollo: " + est.getNotaDesarrollo());
            System.out.println("Nota Matemática: " + est.getNotaMatematica());
            System.out.println("Definitiva: " + est.getDefinitiva());
            System.out.println("Estado: " + est.getEstado());
        }
    }
}


