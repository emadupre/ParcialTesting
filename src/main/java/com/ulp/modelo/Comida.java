/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp.modelo;

/**
 *
 * @author emadupre
 */
public class Comida extends Movil {

    private int cantidadCuracion;
    private int usos;

    public Comida(String nombre, int cantidadCuracion) {
        super(nombre);
        this.cantidadCuracion = cantidadCuracion;
        this.usos = 1;
    }

    public Comida(String nombre, int cantidadCuracion, int usos) {
        super(nombre);
        this.cantidadCuracion = cantidadCuracion;
        this.usos = usos;
    }

    public int usar() {
        if (usos > 0) {
            usos--;
            return cantidadCuracion;
        }
        return 0;
    }

    public int getUsos() {
        return usos;
    }

    public int getCantidadCuracion() {
        return cantidadCuracion;
    }
}
