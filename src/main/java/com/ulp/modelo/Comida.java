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

    public Comida(String nombre, int cantidadCuracion) {
        super(nombre);
        this.cantidadCuracion = cantidadCuracion;
    }

    public int getCantidadCuracion() {
        return cantidadCuracion;
    }
}
