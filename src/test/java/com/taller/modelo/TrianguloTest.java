package com.taller.modelo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Triangulo")
class TrianguloTest {

    @Nested
    @DisplayName("constructor")
    class Constructor {

        @Test
        @DisplayName("deberia crear un triangulo con lados validos")
        void deberiaCrearTrianguloValido() {
            Triangulo triangulo = new Triangulo(3.0, 4.0, 5.0);

            assertEquals(3.0, triangulo.getLadoA());
            assertEquals(4.0, triangulo.getLadoB());
            assertEquals(5.0, triangulo.getLadoC());
        }

        @Test
        @DisplayName("deberia lanzar excepcion con lado cero")
        void deberiaLanzarExcepcionConLadoCero() {
            assertThrows(
                IllegalArgumentException.class,
                () -> new Triangulo(0, 4.0, 5.0)
            );
        }

        @Test
        @DisplayName("deberia lanzar excepcion si no cumple desigualdad triangular")
        void deberiaLanzarExcepcionPorDesigualdadTriangular() {
            // Un lado no puede ser mayor o igual a la suma de los otros dos
            IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> new Triangulo(1.0, 2.0, 10.0)
            );

            assertTrue(excepcion.getMessage().contains("desigualdad triangular"));
        }
    }

    @Nested
    @DisplayName("calcularArea")
    class CalcularArea {

        @Test
        @DisplayName("deberia calcular el area de un triangulo 3-4-5 (rectangulo)")
        void deberiaCalcularAreaTriangulo345() {
            Triangulo triangulo = new Triangulo(3.0, 4.0, 5.0);

            double area = triangulo.calcularArea();

            // Area de triangulo rectangulo 3-4-5 = (3*4)/2 = 6
            assertEquals(6.0, area, 0.0001);
        }

        @Test
        @DisplayName("deberia calcular el area de un triangulo equilatero")
        void deberiaCalcularAreaTrianguloEquilatero() {
            Triangulo equilatero = new Triangulo(6.0, 6.0, 6.0);

            double area = equilatero.calcularArea();

            // Area equilatero = (sqrt(3)/4) * lado^2 = 15.5885
            assertEquals(15.5885, area, 0.0001);
        }
    }

    @Nested
    @DisplayName("calcularPerimetro")
    class CalcularPerimetro {

        @Test
        @DisplayName("deberia calcular el perimetro como la suma de los tres lados")
        void deberiaCalcularPerimetro() {
            Triangulo triangulo = new Triangulo(3.0, 4.0, 5.0);

            assertEquals(12.0, triangulo.calcularPerimetro());
        }
    }

    @Nested
    @DisplayName("clasificacion del triangulo")
    class Clasificacion {

        @Test
        @DisplayName("deberia identificar un triangulo equilatero")
        void deberiaSerEquilatero() {
            Triangulo equilatero = new Triangulo(5.0, 5.0, 5.0);

            assertTrue(equilatero.esEquilatero());
            assertTrue(equilatero.esIsosceles()); // todo equilatero es isosceles
        }

        @Test
        @DisplayName("deberia identificar un triangulo isosceles no equilatero")
        void deberiaSerIsoscelesNoEquilatero() {
            Triangulo isosceles = new Triangulo(5.0, 5.0, 3.0);

            assertTrue(isosceles.esIsosceles());
            assertFalse(isosceles.esEquilatero());
        }

        @Test
        @DisplayName("deberia identificar un triangulo escaleno")
        void deberiaSerEscaleno() {
            Triangulo escaleno = new Triangulo(3.0, 4.0, 5.0);

            assertFalse(escaleno.esEquilatero());
            assertFalse(escaleno.esIsosceles());
        }
    }

    // Ejemplo de test parametrizado: multiples casos en un solo metodo
    @ParameterizedTest(name = "triangulo ({0}, {1}, {2}) tiene perimetro {3}")
    @DisplayName("deberia calcular perimetros con diferentes valores")
    @CsvSource({
        "3.0, 4.0, 5.0, 12.0",
        "5.0, 5.0, 5.0, 15.0",
        "6.0, 8.0, 10.0, 24.0"
    })
    void deberiaCalcularPerimetrosParametrizados(
            double a, double b, double c, double perimetroEsperado) {

        Triangulo triangulo = new Triangulo(a, b, c);

        assertEquals(perimetroEsperado, triangulo.calcularPerimetro());
    }

    @Test
    @DisplayName("obtenerNombre deberia retornar 'Triangulo'")
    void deberiaRetornarNombreCorrecto() {
        Triangulo triangulo = new Triangulo(3.0, 4.0, 5.0);

        assertEquals("Triangulo", triangulo.obtenerNombre());
    }
}
