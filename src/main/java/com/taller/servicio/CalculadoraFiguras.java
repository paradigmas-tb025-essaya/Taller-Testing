package com.taller.servicio;

import com.taller.modelo.Figura;
import java.util.List;

/**
 * Servicio que opera sobre colecciones de figuras.
 * Demuestra el uso de polimorfismo: trabaja con la interfaz Figura
 * sin conocer las implementaciones concretas.
 */
public class CalculadoraFiguras {

    public double sumarAreas(List<Figura> figuras) {
        if (figuras == null || figuras.isEmpty()) {
            throw new IllegalArgumentException("La lista de figuras no puede ser nula o vacia");
        }
        double total = 0;
        for (Figura figura : figuras) {
            total += figura.calcularArea();
        }
        return total;
    }

    public double sumarPerimetros(List<Figura> figuras) {
        if (figuras == null || figuras.isEmpty()) {
            throw new IllegalArgumentException("La lista de figuras no puede ser nula o vacia");
        }
        double total = 0;
        for (Figura figura : figuras) {
            total += figura.calcularPerimetro();
        }
        return total;
    }

    public Figura obtenerFiguraMayor(List<Figura> figuras) {
        if (figuras == null || figuras.isEmpty()) {
            throw new IllegalArgumentException("La lista de figuras no puede ser nula o vacia");
        }
        Figura mayor = figuras.get(0);
        for (int i = 1; i < figuras.size(); i++) {
            if (figuras.get(i).calcularArea() > mayor.calcularArea()) {
                mayor = figuras.get(i);
            }
        }
        return mayor;
    }

    public Figura obtenerFiguraMenor(List<Figura> figuras) {
        if (figuras == null || figuras.isEmpty()) {
            throw new IllegalArgumentException("La lista de figuras no puede ser nula o vacia");
        }
        Figura menor = figuras.get(0);
        for (int i = 1; i < figuras.size(); i++) {
            if (figuras.get(i).calcularArea() < menor.calcularArea()) {
                menor = figuras.get(i);
            }
        }
        return menor;
    }

    public double calcularAreaPromedio(List<Figura> figuras) {
        return sumarAreas(figuras) / figuras.size();
    }
}
