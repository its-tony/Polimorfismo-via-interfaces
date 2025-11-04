/*
 * Autor: Antony Portillo
 * Proyecto: Inventario de Dispositivos (MVC / catálogo en memoria)
 * Descripción: Clase base {abstract} para modelar dispositivos heterogéneos.
 *              Define identidad, metadatos y consumo; provee orden natural
 *              por consumo (Comparable<Dispositivo>) para listados/ordenación.
 * Notas:
 *  - Cumple encapsulación y validaciones de entrada.
 *  - Pensada para extender: SensorSuelo, EstacionMeteo, DronRiego, etc.
 * Actualización: se reforzó validación en setters y ctor; toString compacto;
 * compareTo implementado por consumoW (ascendente) como orden natural.
 */

package dominio;

/**
 * Clase abstracta que representa un dispositivo genérico
 * Todos los tipos de dispositivos (sensores, drones, estaciones)
 * heredan de esta clase.
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {

    private final String id;
    private String nombre;
    private String fabricante;
    private int consumoW;

    /**
     * @param id         identificador único (no nulo/ vacío)
     * @param nombre     nombre legible (no nulo/ vacío)
     * @param fabricante fabricante (no nulo/ vacío)
     * @param consumoW   consumo en watts (>= 0)
     */
    public Dispositivo(String id, String nombre, String fabricante, int consumoW) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID no puede ser nulo ni vacío.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vacío.");
        }
        if (fabricante == null || fabricante.isBlank()) {
            throw new IllegalArgumentException("El fabricante no puede ser nulo ni vacío.");
        }
        if (consumoW < 0) {
            throw new IllegalArgumentException("El consumo no puede ser negativo.");
        }

        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoW = consumoW;
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public int getConsumoW() { return consumoW; }

    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("Nombre inválido");
        this.nombre = nombre;
    }

    public void setFabricante(String fabricante) {
        if (fabricante == null || fabricante.isBlank())
            throw new IllegalArgumentException("Fabricante inválido");
        this.fabricante = fabricante;
    }

    public void setConsumoW(int consumoW) {
        if (consumoW < 0)
            throw new IllegalArgumentException("Consumo no puede ser negativo");
        this.consumoW = consumoW;
    }

    /**
     * Representación compacta para listados/depuración
     */
    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Consumo: %dW",
                id, nombre, fabricante, consumoW);
    }

    /**
     * Orden natural por consumo en watts (ascendente)
     */
    @Override
    public int compareTo(Dispositivo otro) {
        return Integer.compare(this.consumoW, otro.consumoW);
    }
}
