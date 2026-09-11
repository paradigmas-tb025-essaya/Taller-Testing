package com.taller.modelo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Circulo")
class CirculoTest {

    @Nested
    @DisplayName("constructor")
    class Constructor {

        @Test
        @DisplayName("deberia crear un circulo con radio valido")
        void deberiaCrearCirculoConRadioValido() {
            Circulo circulo = new Circulo(5.0);

            assertEquals(5.0, circulo.getRadio());
        }

        @Test
        @DisplayName("deberia lanzar excepcion con radio cero")
        void deberiaLanzarExcepcionConRadioCero() {
            IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> new Circulo(0)
            );

            assertEquals("El radio debe ser mayor a cero", excepcion.getMessage());
        }

        @Test
        @DisplayName("deberia lanzar excepcion con radio negativo")
        void deberiaLanzarExcepcionConRadioNegativo() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Circulo(-3.0)
            );
        }
    }

    @Nested
    @DisplayName("calcularArea")
    class CalcularArea {

        @Test
        @DisplayName("deberia calcular el area correctamente para radio 1")
        void deberiaCalcularAreaParaRadioUno() {
            // Arrange
            Circulo circulo = new Circulo(1.0);

            // Act
            double area = circulo.calcularArea();

            // Assert
            assertEquals(Math.PI, area, 0.0001);
        }

        @Test
        @DisplayName("deberia calcular el area correctamente para radio 5")
        void deberiaCalcularAreaParaRadioCinco() {
            Circulo circulo = new Circulo(5.0);

            double area = circulo.calcularArea();

            assertEquals(78.5398, area, 0.0001);
        }
    }

    @Nested
    @DisplayName("calcularPerimetro")
    class CalcularPerimetro {

        @Test
        @DisplayName("deberia calcular el perimetro correctamente")
        void deberiaCalcularPerimetro() {
            Circulo circulo = new Circulo(3.0);

            double perimetro = circulo.calcularPerimetro();

            assertEquals(2 * Math.PI * 3.0, perimetro, 0.0001);
        }
    }

    @Test
    @DisplayName("obtenerNombre deberia retornar 'Circulo'")
    void deberiaRetornarNombreCorrecto() {
        Circulo circulo = new Circulo(1.0);

        assertEquals("Circulo", circulo.obtenerNombre());
    }
}
