package com.taller.modelo;

public class Triangulo implements Figura {

    private final double ladoA;
    private final double ladoB;
    private final double ladoC;

    public Triangulo(double ladoA, double ladoB, double ladoC) {
        if (ladoA <= 0 || ladoB <= 0 || ladoC <= 0) {
            throw new IllegalArgumentException("Los lados deben ser mayores a cero");
        }
        if (!esTrianguloValido(ladoA, ladoB, ladoC)) {
            throw new IllegalArgumentException(
                "Los lados no forman un triangulo valido (desigualdad triangular)");
        }
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    private boolean esTrianguloValido(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    public double getLadoA() {
        return ladoA;
    }

    public double getLadoB() {
        return ladoB;
    }

    public double getLadoC() {
        return ladoC;
    }

    public boolean esEquilatero() {
        return Double.compare(ladoA, ladoB) == 0 && Double.compare(ladoB, ladoC) == 0;
    }

    public boolean esIsosceles() {
        return Double.compare(ladoA, ladoB) == 0
            || Double.compare(ladoA, ladoC) == 0
            || Double.compare(ladoB, ladoC) == 0;
    }

    @Override
    public double calcularArea() {
        // Formula de Heron
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
    }

    @Override
    public double calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }

    @Override
    public String obtenerNombre() {
        return "Triangulo";
    }
}
