package mx.com.cuh.tendak.compuesto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mx.com.cuh.tendak.componente.ComponenteCarrito;

/** Compuesto: administra componentes y recorre sus hijos recursivamente. */
public class ConjuntoElectronico implements ComponenteCarrito {
    private final String nombre;
    private final List<ComponenteCarrito> componentes = new ArrayList<>();

    public ConjuntoElectronico(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El conjunto debe tener nombre.");
        }
        this.nombre = nombre;
    }

    public void agregar(ComponenteCarrito componente) {
        if (componente == null) {
            throw new IllegalArgumentException("No se puede agregar un componente nulo.");
        }
        componentes.add(componente);
    }

    public boolean quitar(ComponenteCarrito componente) {
        return componentes.remove(componente);
    }

    public List<ComponenteCarrito> obtenerComponentes() {
        return Collections.unmodifiableList(componentes);
    }

    @Override
    public void mostrarEstado(String sangria) {
        System.out.println(sangria + "+ " + nombre);
        for (ComponenteCarrito componente : componentes) {
            componente.mostrarEstado(sangria + "  ");
        }
    }

    @Override
    public double obtenerConsumoTotal() {
        double total = 0;
        for (ComponenteCarrito componente : componentes) {
            total += componente.obtenerConsumoTotal();
        }
        return total;
    }

    @Override
    public String obtenerNombre() {
        return nombre;
    }
}
