/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp.modelo;

/**
 *
 * @author emadupre
 */
public abstract class Personaje {

    protected String nombre;
    protected int vidaMaxima;
    protected int vida;
    protected int capacidadOfensiva;

    public Personaje(String nombre, int vidaMaxima, int capacidadOfensiva) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.capacidadOfensiva = capacidadOfensiva;
    }

    public void recibirDanio(int danio) {
        vida -= danio;
        if (vida < 0) {
            vida = 0;
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida < 0) {
            this.vida = 0;
        } else if (vida > vidaMaxima) {
            this.vida = vidaMaxima;
        } else {
            this.vida = vida;
        }

    }

    public int getCapacidadOfensiva() {
        return capacidadOfensiva;
    }
}
