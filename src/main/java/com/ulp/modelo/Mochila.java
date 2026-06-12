/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emadupre
 */
public class Mochila {

    private int capacidad;
    private List<Movil> items;

    public Mochila(int capacidadInicial) {
        this.capacidad = capacidadInicial;
        this.items = new ArrayList<>();
    }

    public boolean agregar(Movil obj) {
        if (items.size() >= capacidad) {
            return false;
        }
        items.add(obj);
        return true;
    }

    public void expandirCapacidad(int extra) {
        this.capacidad += extra;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getCantidadItems() {
        return items.size();
    }
}
