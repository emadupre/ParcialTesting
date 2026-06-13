/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

import com.ulp.modelo.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

/**
 *
 * @author emadupre
 */
public class MochilaTest {

    Heroe heroe;
    Movil manzana, pera, pan, queso;

    @BeforeAll
    static void initAll() {
        System.out.println("Inciando prueba de mochila");
    }

    @BeforeEach
    void setUp(TestInfo testInfo) {
        System.out.println("Ejecutando: " + testInfo.getDisplayName());
        heroe = new Heroe("Indio Solari", 100, 10);
        manzana = new Comida("Manzana", 50);
        pera = new Comida("Pera", 30);
        queso = new Comida("Queso", 20);
        pan = new Comida("Pan", 15);
    }

    @AfterEach
    void tearDown() {
        System.out.println("Prueba terminada");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("Terminaron las pruebasde la mochi");
    }

    @Test
    @DisplayName("Caso A: Guardar 3 objetos con la mochi vacia")
    void testGuardarObjetosHastaLimite() {
        assertTrue(heroe.guardarObjeto(manzana), "Guarda la manzana");
        assertTrue(heroe.guardarObjeto(pera), "Guarda la pera");
        assertTrue(heroe.guardarObjeto(queso), "Guarda el queso");
        assertEquals(3, heroe.getMochila().getCantidadItems(), "Hay 3 items");
    }

    @Test
    @DisplayName("Caso B: Rechazar guardar, supera el limite")
    void testRechazarGuardarAlSuperarLimite() {
        heroe.guardarObjeto(manzana);
        heroe.guardarObjeto(pera);
        heroe.guardarObjeto(queso);
        // se llena la mochi
        assertFalse(heroe.guardarObjeto(pan), "No hay lugar para guardar más");
        assertEquals(3, heroe.getMochila().getCantidadItems(), "Hay 3 elementos en la mochi");
    }

    @Test
    @DisplayName("Caso C: Ampliar capacidad y guardar mas")
    void testAmpliarCapacidad() {
        heroe.guardarObjeto(manzana);
        heroe.guardarObjeto(pera);
        heroe.guardarObjeto(queso);
        heroe.ampliarMochila(2);

        assertTrue(heroe.guardarObjeto(pan), "Se guardo el 4 elemento, el pancito papa");
        assertEquals(4, heroe.getMochila().getCantidadItems(), "Hay 4 items");
    }

}
