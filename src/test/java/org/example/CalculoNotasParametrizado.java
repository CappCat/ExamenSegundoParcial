package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculoNotasParametrizado {

    @BeforeEach
    void setUp() {
        System.out.println("Iniciando prueba parametrizada...");
    }

    @AfterEach
    void finish() {
        System.out.println("Prueba parametrizada finalizada.");
    }

    @DisplayName("Calcular promedio desde archivo CSV")
    @ParameterizedTest
    @CsvFileSource(resources = "/promedios.csv", numLinesToSkip = 1)
    void testPromedioDesdeArchivo(double n1, double n2, double n3, double esperado) {
        double[] notas = {n1, n2, n3};
        double resultado = CalculoNotas.promedio(notas);
        assertEquals(esperado, resultado, 0.001);
    }


    @DisplayName("Calcular promedio de una sola nota")
    @ParameterizedTest
    @ValueSource(doubles = {0.0, 4.5, 7.0, 10.0})
    void testPromedioUnaSolaNota(double nota) {
        double[] notas = {nota};
        double resultado = CalculoNotas.promedio(notas);
        assertEquals(nota, resultado, 0.0001);
    }

}
