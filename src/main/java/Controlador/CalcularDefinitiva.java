/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

/**
 *
 * @author jeron
 */
    

import Modelo.modelo;
import Vista.vista;

public class CalcularDefinitiva {

    public static void main(String[] args) {

        vista vista = new vista();

        int n = vista.pedirCantidadEstudiantes();

        modelo[] estudiantes = new modelo[n];

        for (int i = 0; i < n; i++) {

            modelo modelo = new modelo();

            int codigo = vista.pedirCodigo();
            String nombre = vista.pedirNombre();
            double notaDesarrollo = vista.pedirNotaDesarrollo();
            double notaMatematica = vista.pedirNotaMatematica();

            modelo.setCodigo(codigo);
            modelo.setNombre(nombre);
            modelo.setNotaDesarrollo(notaDesarrollo);
            modelo.setNotaMatematica(notaMatematica);

            modelo.calcularDefinitiva();
            modelo.determinarEstado();

            estudiantes[i] = modelo;
        }

        vista.mostrarEstudiantes(estudiantes);
    }
}




