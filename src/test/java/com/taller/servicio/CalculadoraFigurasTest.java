package com.taller.servicio;

import com.taller.modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CalculadoraFiguras")
class CalculadoraFigurasTest {

    private CalculadoraFiguras calculadora;

    // @BeforeEach se ejecuta antes de cada test, garantizando un estado limpio
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraFiguras();
    }

    @Nested
    @DisplayName("sumarAreas")
    class SumarAreas {

        @Test
        @DisplayName("deberia sumar las areas de multiples figuras (polimorfismo)")
        void deberiaSumarAreasDeMultiplesFiguras() {
            // Arrange - creamos figuras de diferentes tipos
            Circulo circulo = new Circulo(1.0);         // area = PI
            Rectangulo rectangulo = new Rectangulo(3.0, 4.0); // area = 12
            Triangulo triangulo = new Triangulo(3.0, 4.0, 5.0); // area = 6

            // La lista acepta cualquier implementacion de Figura (polimorfismo)
            List<Figura> figuras = Arrays.asList(circulo, rectangulo, triangulo);

            // Act
            double totalAreas = calculadora.sumarAreas(figuras);

            // Assert
            double esperado = Math.PI + 12.0 + 6.0;
            assertEquals(esperado, totalAreas, 0.0001);
        }

        @Test
        @DisplayName("deberia funcionar con una sola figura")
        void deberiaFuncionarConUnaFigura() {
            List<Figura> figuras = Collections.singletonList(new Rectangulo(2.0, 3.0));

            double total = calculadora.sumarAreas(figuras);

            assertEquals(6.0, total);
        }

        @Test
        @DisplayName("deberia lanzar excepcion con lista nula")
        void deberiaLanzarExcepcionConListaNula() {
            assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.sumarAreas(null)
            );
        }

        @Test
        @DisplayName("deberia lanzar excepcion con lista vacia")
        void deberiaLanzarExcepcionConListaVacia() {
            assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.sumarAreas(Collections.emptyList())
            );
        }
    }

    @Nested
    @DisplayName("sumarPerimetros")
    class SumarPerimetros {

        @Test
        @DisplayName("deberia sumar los perimetros de multiples figuras")
        void deberiaSumarPerimetros() {
            Rectangulo r1 = new Rectangulo(2.0, 3.0); // perimetro = 10
            Rectangulo r2 = new Rectangulo(4.0, 5.0); // perimetro = 18

            List<Figura> figuras = Arrays.asList(r1, r2);

            assertEquals(28.0, calculadora.sumarPerimetros(figuras));
        }
    }

    @Nested
    @DisplayName("obtenerFiguraMayor")
    class ObtenerFiguraMayor {

        @Test
        @DisplayName("deberia retornar la figura con mayor area")
        void deberiaRetornarFiguraMayor() {
            Circulo pequeno = new Circulo(1.0);
            Rectangulo grande = new Rectangulo(10.0, 10.0); // area = 100
            Triangulo mediano = new Triangulo(3.0, 4.0, 5.0); // area = 6

            List<Figura> figuras = Arrays.asList(pequeno, grande, mediano);

            Figura mayor = calculadora.obtenerFiguraMayor(figuras);

            assertSame(grande, mayor);
        }

        @Test
        @DisplayName("deberia retornar la unica figura si la lista tiene un elemento")
        void deberiaRetornarUnicaFigura() {
            Circulo unico = new Circulo(5.0);
            List<Figura> figuras = Collections.singletonList(unico);

            Figura mayor = calculadora.obtenerFiguraMayor(figuras);

            assertSame(unico, mayor);
        }
    }

    @Nested
    @DisplayName("obtenerFiguraMenor")
    class ObtenerFiguraMenor {

        @Test
        @DisplayName("deberia retornar la figura con menor area")
        void deberiaRetornarFiguraMenor() {
            Circulo pequeno = new Circulo(1.0); // area = PI ~3.14
            Rectangulo grande = new Rectangulo(10.0, 10.0);
            Triangulo mediano = new Triangulo(3.0, 4.0, 5.0); // area = 6

            List<Figura> figuras = Arrays.asList(grande, mediano, pequeno);

            Figura menor = calculadora.obtenerFiguraMenor(figuras);

            assertSame(pequeno, menor);
        }
    }

    @Nested
    @DisplayName("calcularAreaPromedio")
    class CalcularAreaPromedio {

        @Test
        @DisplayName("deberia calcular el promedio de areas correctamente")
        void deberiaCalcularPromedio() {
            // Usamos rectangulos para facilitar el calculo
            Rectangulo r1 = new Rectangulo(2.0, 3.0); // area = 6
            Rectangulo r2 = new Rectangulo(4.0, 5.0); // area = 20
            Rectangulo r3 = new Rectangulo(1.0, 4.0); // area = 4

            List<Figura> figuras = Arrays.asList(r1, r2, r3);

            double promedio = calculadora.calcularAreaPromedio(figuras);

            // (6 + 20 + 4) / 3 = 10
            assertEquals(10.0, promedio, 0.0001);
        }
    }
}
