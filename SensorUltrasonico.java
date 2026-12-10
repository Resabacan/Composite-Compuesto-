package mx.com.cuh.tendak.hoja;

import mx.com.cuh.tendak.componente.ComponenteCarrito;

/** Hoja: representa el sensor ultrasónico individual, sin hijos. */
public class SensorUltrasonico implements ComponenteCarrito {
    private final String nombre;
    private final double consumoWatts;

    public SensorUltrasonico(String nombre, double consumoWatts) {
        if (nombre == null || nombre.trim().isEmpty() || consumoWatts < 0) {
            throw new IllegalArgumentException("Datos del sensor no válidos.");
        }
        this.nombre = nombre;
        this.consumoWatts = consumoWatts;
    }

    @Override
    public void mostrarEstado(String sangria) {
        System.out.printf("%s- %s: consumo %.1f W%n", sangria, nombre, consumoWatts);
    }

    @Override
    public double obtenerConsumoTotal() {
        return consumoWatts;
    }

    @Override
    public String obtenerNombre() {
        return nombre;
    }
}
