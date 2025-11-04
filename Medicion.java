/*
 * Autor: Antony Portillo
 * Proyecto: Inventario de Dispositivos (MVC / catálogo en memoria)
 * Descripción: Objeto de valor inmutable que representa el resultado de una
 *              medición (valor + unidad + timestamp). Es usado por cualquier
 *              dispositivo que implemente la interfaz Medible.
 * Notas:
 *  - Inmutable: todos los campos son final y se validan en el ctor
 *  - Se expone factoría estática ahora(valor, unidad) que marca Instant.now()
 *  - Se integra con MVC: no imprime; la VistaConsola formatea la salida
 * Auxiliares: Kevin Villagran y Esteban Carcamo (los mejores :D)
 *
 * Actualización: se añadieron equals/hashCode para facilitar pruebas y uso
 * en colecciones; se reforzó validación de unidad y timestamp no nulos
 */

package dominio;

import java.time.Instant;
import java.util.Objects;

/**
 * Representa el resultado de una medición
 * Clase inmutable: segura para compartir entre hilos
 */
public final class Medicion {
    private final double valor;
    private final String unidad;
    private final Instant timestamp;

    /**
     * Crea una Medicion con todos sus datos :D
     * @param valor     magnitud medida
     * @param unidad    unidad (no nula ni vacía), ej. "°C", "%", "pH"
     * @param timestamp instante de captura (no nulo)
     */
    public Medicion(double valor, String unidad, Instant timestamp) {
        if (unidad == null || unidad.isBlank()) {
            throw new IllegalArgumentException("La unidad no puede ser nula ni vacía");
        }
        this.valor = valor;
        this.unidad = unidad;
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp no puede ser nulo");
    }

    /**
     * Factoría que fija el timestamp al instante actual
     */
    public static Medicion ahora(double valor, String unidad) {
        return new Medicion(valor, unidad, Instant.now());
    }

    public double getValor() {
        return valor;
    }

    public String getUnidad() {
        return unidad;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Medicion{" +
                "valor=" + valor +
                ", unidad='" + unidad + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Medicion)) return false;
        Medicion m = (Medicion) o;
        return Double.compare(m.valor, valor) == 0
                && unidad.equals(m.unidad)
                && timestamp.equals(m.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, unidad, timestamp);
    }
}
