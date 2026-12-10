package mx.com.cuh.tendak.componente;

/** Componente común para hojas y estructuras compuestas del carrito. */
public interface ComponenteCarrito {
    void mostrarEstado(String sangria);
    double obtenerConsumoTotal();
    String obtenerNombre();
}
