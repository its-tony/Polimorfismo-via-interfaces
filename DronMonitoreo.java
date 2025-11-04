// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Clase concreta que representa un dron de monitoreo ambiental
//              capaz de realizar mediciones de temperatura o calidad del aire
//              y registrar eventos de vuelo o captura de datos
// Notas:
//  - Hereda de Dispositivo e implementa Medible y Registrable
//  - Simula mediciones de temperatura y humedad

// Actualización: se añadió bitácora interna para registro de vuelos y
//                métodos simulados de medición sin imprimir en consola

package dominio;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Representa un dron de monitoreo ambiental que puede medir y registrar eventos
public class DronMonitoreo extends Dispositivo implements Medible, Registrable {

    private boolean camaraIR;            // cámara infrarroja disponible
    private int autonomiaMin;            // autonomía de vuelo en minutos
    private final Random random = new Random();
    private final List<String> bitacora = new ArrayList<>();

    public DronMonitoreo(String id, String nombre, String fabricante, int consumoW,
                         boolean camaraIR, int autonomiaMin) {
        super(id, nombre, fabricante, consumoW);
        if (autonomiaMin <= 0)
            throw new IllegalArgumentException("autonomiaMin debe ser > 0");
        this.camaraIR = camaraIR;
        this.autonomiaMin = autonomiaMin;
        registrarEvento("dron de monitoreo inicializado");
    }

    public boolean isCamaraIR() { return camaraIR; }
    public void setCamaraIR(boolean camaraIR) { this.camaraIR = camaraIR; }

    public int getAutonomiaMin() { return autonomiaMin; }
    public void setAutonomiaMin(int autonomiaMin) {
        if (autonomiaMin <= 0)
            throw new IllegalArgumentException("autonomiaMin debe ser > 0");
        this.autonomiaMin = autonomiaMin;
        registrarEvento("autonomía actualizada a " + autonomiaMin + " min");
    }

    // Simula una medición ambiental
    // Devuelve un valor entre 15 y 40 grados Celsius
    @Override
    public Medicion medir() {
        double valor = 15 + (random.nextDouble() * 25);
        return new Medicion(valor, "°C", Instant.now());
    }

    // Reporte textual de la última medición
    @Override
    public String reportar() {
        Medicion medicion = medir();
        return "Dron [" + getNombre() + "] -> Temperatura: " +
                String.format("%.2f", medicion.getValor()) + " " + medicion.getUnidad() +
                (camaraIR ? " | Modo IR activo" : "");
    }

    // Guarda mensaje en bitácora interna sin imprimir
    @Override
    public void registrarEvento(String msg) {
        if (msg != null && !msg.isBlank()) {
            bitacora.add(msg);
        }
    }

    public List<String> getBitacora() {
        return new ArrayList<>(bitacora); // copia defensiva
    }

    @Override
    public String toString() {
        return super.toString() +
               " | Cámara IR=" + (camaraIR ? "Sí" : "No") +
               " | Autonomía=" + autonomiaMin + "min";
    }
}
