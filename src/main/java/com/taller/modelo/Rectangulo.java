package com.taller.modelo;

public class Rectangulo implements Figura {

    private final double ancho;
    private final double alto;

    public Rectangulo(double ancho, double alto) {
        if (ancho <= 0 || alto <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores a cero");
        }
        this.ancho = ancho;
        this.alto = alto;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public boolean esCuadrado() {
        return Double.compare(ancho, alto) == 0;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (ancho + alto);
    }

    @Override
    public String obtenerNombre() {
        return "Rectangulo";
    }
}
