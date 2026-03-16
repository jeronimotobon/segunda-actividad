/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author jeron
 */
public class modeloTest {
    
    public modeloTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getCodigo method, of class modelo.
     */
    @Test
    public void testGetCodigo() {
        System.out.println("getCodigo");
        modelo instance = new modelo();
        int expResult = 0;
        int result = instance.getCodigo();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setCodigo method, of class modelo.
     */
    @Test
    public void testCalcularDefinitiva() {

        modelo modelo = new modelo();
        modelo.setNotaDesarrollo(4.0);
        modelo.setNotaMatematica(3.0);

        modelo.calcularDefinitiva();

        double resultado = modelo.getDefinitiva();

        assertEquals(3.6, resultado, 0.01, 
                "La definitiva debería ser 3.6");
    }

    @Test
    public void testDeterminarEstado() {

        modelo modelo = new modelo();
        modelo.setNotaDesarrollo(5.0);
        modelo.setNotaMatematica(4.0);

        modelo.calcularDefinitiva();
        modelo.determinarEstado();

        String resultado = modelo.getEstado();

        assertEquals("SI APRUEBA", resultado);
    }
}