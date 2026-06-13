/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp.modelo;

/**
 *
 * @author emadupre
 */
public class Heroe extends Personaje {

    private Mochila mochila;

    public Heroe(String nombre, int vidaMaxima, int capacidadOfensiva) {
        super(nombre, vidaMaxima, capacidadOfensiva);
        this.mochila = new Mochila(3);
    }

    public void atacar(Enemigo enemigo) {
        enemigo.recibirDanio(this.capacidadOfensiva);
    }

    public boolean guardarObjeto(Movil obj) {
        return mochila.agregar(obj);
    }

    public void ampliarMochila(int extra) {
        mochila.expandirCapacidad(extra);
    }

    public void curarVida(Comida comida) {
        if (comida == null) {
            throw new NullPointerException("Error, la comida no es comida :p");
        }
        if (!mochila.contiene(comida)) {
            throw new NullPointerException("La comida no está en la mochila");
        }
        int curacion = comida.usar();
        setVida(vida + curacion);
        if (comida.getUsos() <= 0) {
            mochila.removerItem(comida);
        }
    }

    public Mochila getMochila() {
        return mochila;
    }

}
