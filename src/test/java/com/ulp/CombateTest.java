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
    static Heroe heroeBase;
    Heroe heroe;
    Enemigo enemigo;
    
    @BeforeAll
    static void initAll(){
        System.out.println("Iniciando pruebas");
    }
    
    @BeforeEach
    void setUp(TestInfo testInfo){
        System.out.println("Ejecutando: " + testInfo.getDisplayName());
    }
    
    @AfterEach
    void tearDown(){
        System.out.println("Prueba finalizada");
    }
    
    @AfterAll
    static void tearDownAll(){
        System.out.println("Terminaron las pruebas");
    }
    
    @Test
    @DisplayName("Enemigo recibe daño pero no muere")
    void testCombate_EnemigoRecibeDaño(){
        heroe = new Heroe("Juanjo", 100, 30);
        enemigo = new Enemigo("Hongo", 54);
        heroe.atacar(enemigo);
        
        assertEquals(24, enemigo.getVida(), "La vida debe ser 54-30=24");
        assertTrue(enemigo.estaVivo(),"El enemigo sigue vivo");
    }
    
    @Test
    @DisplayName("Enemigo muere")
    void testCombate_EnemigoMuere(){
        heroe = new Heroe("Juanjo", 100,54);
        enemigo = new Enemigo("Dragon", 54);
        heroe.atacar(enemigo);
        
        assertEquals(0, enemigo.getVida(), "La vida es 0");
        assertFalse(enemigo.estaVivo(),"El enemigo muere");
    }
    
    @Test
    @DisplayName("Mucho Daño")
    void testCombate_MuchoDaño(){
        heroe = new Heroe("Juanjo", 100, 80);
        enemigo = new Enemigo("Jugador de River", 54);
        heroe.atacar(enemigo);
        
        assertEquals(0, enemigo.getVida(),"La vida no puede ser menor a 0, debe ser 0");
        assertFalse(enemigo.estaVivo(), "El enemigo muere");
    }
    
}
