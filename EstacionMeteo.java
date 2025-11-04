// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Clase concreta que representa una estación meteorológica capaz
//              de medir temperatura humedad y registrar eventos locales
// Notas:
//  - Hereda de Dispositivo e implementa Medible y Registrable
//  - Usa la clase Medicion para devolver lecturas con timestamp
//  - Simula valores de temperatura entre 10 y 35°C y humedad entre 30 y 90%
//
// Actualización: clase alineada al UML agregando simulación de medición y
//                toString extendido para mostrar sensores disponibles

package dominio;

import java.time.Instant;
import java.util.Random;

// Representa una estación meteorológica con sensores de temperatura y humedad
public class EstacionMeteo extends Dispositivo implements Medible, Registrable {

    private boolean tienePluv;
    private boolean anemometro;
    private final Random random = new Random();

    public EstacionMeteo(String id, String nombre, String fabricante, int consumoW,
                         boolean tienePluv, boolean anemometro) {
        super(id, nombre, fabricante, consumoW);
        this.tienePluv = tienePluv;
        this.anemometro = anemometro;
    }

    public boolean isTienePluv() {
        return tienePluv;
    }

    public void setTienePluv(boolean tienePluv) {
        this.tienePluv = tienePluv;
    }

    public boolean isAnemometro() {
        return anemometro;
    }

    public void setAnemometro(boolean anemometro) {
        this.anemometro = anemometro;
    }

    // Simula una medición de temperatura entre 10 y 35 grados Celsius
    @Override
    public Medicion medir() {
        double temperatura = 10 + (random.nextDouble() * 25);
        return new Medicion(temperatura, "°C", Instant.now());
    }

    // Genera un reporte legible con la medición simulada
    @Override
    public String reportar() {
        Medicion medicion = medir();
        double humedad = 30 + (random.nextDouble() * 60);
        return "Estación [" + getNombre() + "] -> Temp: " + 
               String.format("%.1f", medicion.getValor()) + medicion.getUnidad() +
               " | Humedad: " + String.format("%.1f", humedad) + "%";
    }

    // Registra un evento simbólico (solo imprime un log de texto)
    @Override
    public void registrarEvento(String msg) {
        System.out.println("[LOG EstacionMeteo] " + msg);
    }

    @Override
    public String toString() {
        return super.toString() + 
               " | Pluviómetro=" + (tienePluv ? "Sí" : "No") +
               " | Anemómetro=" + (anemometro ? "Sí" : "No");
    }
}
