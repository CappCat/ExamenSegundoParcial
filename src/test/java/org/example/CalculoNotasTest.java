package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculoNotasTest {

    private double[] notasVacías;
    private double[] notasSinInicializar;

    @BeforeEach
    void setUp() {
        notasVacías = new double[]{};
        System.out.println("Iniciando prueba...");
    }

    @AfterEach
    void finish() {
        System.out.println("Prueba finalizada.");
    }


    @DisplayName("Calcular promedio normal")
    @Test
    void testPromedioListaVacia() {

        assertThrows(IllegalArgumentException.class, () -> {
            CalculoNotas.promedio(notasVacías);
        });
    }

    @DisplayName("Calcular promedio con una lista no inicializada")
    @Test
    void testPromedioListaNula() {

        assertThrows(IllegalArgumentException.class, () -> {
            CalculoNotas.promedio(notasSinInicializar);
        });
    }
}