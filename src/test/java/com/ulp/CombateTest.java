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
public class CombateTest {

    Heroe heroe;
    Enemigo enemigo;

    @BeforeAll
    static void initAll() {
        System.out.println("Iniciando pruebas");
    }

    @BeforeEach
    void setUp(TestInfo testInfo) {
        System.out.println("Ejecutando: " + testInfo.getDisplayName());
    }

    @AfterEach
    void tearDown() {
        System.out.println("Prueba finalizada");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("Terminaron las pruebas");
    }

    @Test
    @DisplayName("Caso A: Enemigo recibe daño pero no muere")
    void testGolpeRestaVidaSinMorir() {
        heroe = new Heroe("Juanjo", 100, 20);
        enemigo = new Enemigo("Hongo", 100);
        heroe.atacar(enemigo);
        assertEquals(80, enemigo.getVida(), "Vida esperada 80");
        assertTrue(enemigo.estaVivo(), "El enemigo sigue vivo");
    }

    @Test
    @DisplayName("Caso B: Golpe mata Enemigo")
    void testGolpeMataEnemigo() {
        heroe = new Heroe("Juanjo", 100, 30);
        enemigo = new Enemigo("Dragon", 30);
        heroe.atacar(enemigo);
        assertEquals(0, enemigo.getVida(), "Vida esperada 0");
        assertFalse(enemigo.estaVivo(), "El enemigo muere");
    }

    @Test
    @DisplayName("Caso C: Golpe excesivo no baja de cero")
    void testGolpeExcesivoNoBajaDeCero() {
        heroe = new Heroe("Juanjo", 100, 50);
        enemigo = new Enemigo("Jugador de River", 10);
        heroe.atacar(enemigo);
        assertEquals(0, enemigo.getVida(), "La vida minima debe ser 0");
        assertFalse(enemigo.estaVivo(), "El enemigo muere");
    }

    @Test
    @DisplayName("Caso D: Curar vida con comida")
    void testCurarVida() {
        heroe = new Heroe("Juanjo", 100, 10);
        heroe.setVida(30);
        Comida manzana = new Comida("manzana", 15);
        heroe.guardarObjeto(manzana);
        heroe.curarVida(manzana);
        assertEquals(45, heroe.getVida(), "Vida esperada 45");
    }

    @Test
    @DisplayName("Caso E: No puede curarse si la comida es nula")
    void testNoPuedeCurarse() {
        heroe = new Heroe("Juanjo", 100, 10);
        assertThrows(NullPointerException.class, () -> heroe.curarVida(null));
    }
}
