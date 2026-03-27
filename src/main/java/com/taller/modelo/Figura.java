package com.taller.modelo;

/**
 * Interfaz que representa una figura geometrica.
 * Todas las figuras deben poder calcular su area y perimetro.
 */
public interface Figura {

    double calcularArea();

    double calcularPerimetro();

    String obtenerNombre();
}
