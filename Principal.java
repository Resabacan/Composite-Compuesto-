package mx.com.cuh.tendak.app;

import mx.com.cuh.tendak.componente.ComponenteCarrito;
import mx.com.cuh.tendak.hoja.Motor;
import mx.com.cuh.tendak.hoja.SensorUltrasonico;
import mx.com.cuh.tendak.compuesto.ConjuntoElectronico;

/** Demuestra operaciones uniformes sobre hojas y compuestos. */
public class Principal {
    public static void main(String[] args) {
        System.out.println("=== PATRÓN COMPOSITE - TENDAK 2WD ===");

        ComponenteCarrito motorIzquierdo = new Motor("Motor izquierdo", 3.0);
        ComponenteCarrito sensor = new SensorUltrasonico("Sensor ultrasónico HC-SR04", 0.5);
        ComponenteCarrito motorDerecho = new Motor("Motor derecho", 3.0);

        ConjuntoElectronico conjuntoMotores = new ConjuntoElectronico("Conjunto de motores");
        conjuntoMotores.agregar(motorIzquierdo);
        conjuntoMotores.agregar(motorDerecho);

        ConjuntoElectronico sistemaCarrito = new ConjuntoElectronico("Sistema electrónico TendaK");
        sistemaCarrito.agregar(conjuntoMotores);
        sistemaCarrito.agregar(sensor);

        System.out.println("\n--- MISMA OPERACIÓN SOBRE UNA HOJA ---");
        motorIzquierdo.mostrarEstado("  ");
        System.out.printf("Consumo de la hoja: %.1f W%n", motorIzquierdo.obtenerConsumoTotal());

        System.out.println("\n--- MISMA OPERACIÓN SOBRE EL COMPUESTO ---");
        sistemaCarrito.mostrarEstado("");
        System.out.printf("Consumo recursivo del sistema completo: %.1f W%n",
                sistemaCarrito.obtenerConsumoTotal());

        System.out.println("\n--- PRUEBA DE AGREGAR Y QUITAR ---");
        ComponenteCarrito moduloTemporal = new SensorUltrasonico("Sensor temporal", 0.2);
        sistemaCarrito.agregar(moduloTemporal);
        System.out.printf("Consumo después de agregar: %.1f W%n",
                sistemaCarrito.obtenerConsumoTotal());
        sistemaCarrito.quitar(moduloTemporal);
        System.out.printf("Consumo después de quitar: %.1f W%n",
                sistemaCarrito.obtenerConsumoTotal());

        System.out.println("\n=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
