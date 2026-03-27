package com.taller.modelo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Rectangulo")
class RectanguloTest {

    @Nested
    @DisplayName("constructor")
    class Constructor {

        @Test
        @DisplayName("deberia crear un rectangulo con dimensiones validas")
        void deberiaCrearRectanguloValido() {
            Rectangulo rectangulo = new Rectangulo(4.0, 6.0);

            assertEquals(4.0, rectangulo.getAncho());
            assertEquals(6.0, rectangulo.getAlto());
        }

        @Test
        @DisplayName("deberia lanzar excepcion si el ancho es cero")
        void deberiaLanzarExcepcionConAnchoCero() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangulo(0, 5.0)
            );
        }

        @Test
        @DisplayName("deberia lanzar excepcion si el alto es negativo")
        void deberiaLanzarExcepcionConAltoNegativo() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Rectangulo(5.0, -2.0)
            );
        }
    }

    @Nested
    @DisplayName("calcularArea")
    class CalcularArea {

        @Test
        @DisplayName("deberia calcular el area correctamente")
        void deberiaCalcularArea() {
            Rectangulo rectangulo = new Rectangulo(4.0, 6.0);

            double area = rectangulo.calcularArea();

            assertEquals(24.0, area);
        }

        @Test
        @DisplayName("deberia calcular el area de un cuadrado")
        void deberiaCalcularAreaCuadrado() {
            Rectangulo cuadrado = new Rectangulo(5.0, 5.0);

            assertEquals(25.0, cuadrado.calcularArea());
        }
    }

    @Nested
    @DisplayName("calcularPerimetro")
    class CalcularPerimetro {

        @Test
        @DisplayName("deberia calcular el perimetro correctamente")
        void deberiaCalcularPerimetro() {
            Rectangulo rectangulo = new Rectangulo(3.0, 7.0);

            double perimetro = rectangulo.calcularPerimetro();

            assertEquals(20.0, perimetro);
        }
    }

    @Nested
    @DisplayName("esCuadrado")
    class EsCuadrado {

        @Test
        @DisplayName("deberia retornar true cuando ancho y alto son iguales")
        void deberiaSerCuadrado() {
            Rectangulo cuadrado = new Rectangulo(5.0, 5.0);

            assertTrue(cuadrado.esCuadrado());
        }

        @Test
        @DisplayName("deberia retornar false cuando ancho y alto son diferentes")
        void noDeberiaSerCuadrado() {
            Rectangulo rectangulo = new Rectangulo(4.0, 6.0);

            assertFalse(rectangulo.esCuadrado());
        }
    }

    @Test
    @DisplayName("obtenerNombre deberia retornar 'Rectangulo'")
    void deberiaRetornarNombreCorrecto() {
        Rectangulo rectangulo = new Rectangulo(1.0, 1.0);

        assertEquals("Rectangulo", rectangulo.obtenerNombre());
    }
}
