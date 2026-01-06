package org.example;

public class CalculoNotas {
    public static double promedio(double[] notas) {
        if (notas.length == 0) {
            throw new IllegalArgumentException("La lista de notas no puede estar vacía");
        }
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }

}
