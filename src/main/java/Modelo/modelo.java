/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author jeron
 */


public class modelo {

    private int codigo;
    private String nombre;
    private double notaDesarrollo;
    private double notaMatematica;
    private double definitiva;
    private String estado;

    public modelo() {
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNotaDesarrollo() {
        return notaDesarrollo;
    }

    public void setNotaDesarrollo(double notaDesarrollo) {
        this.notaDesarrollo = notaDesarrollo;
    }

    public double getNotaMatematica() {
        return notaMatematica;
    }

    public void setNotaMatematica(double notaMatematica) {
        this.notaMatematica = notaMatematica;
    }

    public double getDefinitiva() {
        return definitiva;
    }

    public String getEstado() {
        return estado;
    }

    // MÉTODO PARA CALCULAR DEFINITIVA
    public void calcularDefinitiva() {
        definitiva = (notaDesarrollo * 0.6) + (notaMatematica * 0.4);
    }

    // MÉTODO PARA DETERMINAR ESTADO
    public void determinarEstado() {
        if (definitiva >= 3.5) {
            estado = "SI APRUEBA";
        } else {
            estado = "NO APRUEBA";
        }
    }
}

