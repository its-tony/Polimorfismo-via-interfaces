// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Clase concreta que representa un sensor de suelo capaz de medir
//              valores como pH o humedad y registrar eventos locales
// Notas:
//  - Hereda de Dispositivo e implementa Medible y Registrable
//  - Usa la clase Medicion para devolver lecturas con timestamp
//  - Simula valores aleatorios para la medición actual
//
// Actualización: clase alineada al UML agregando validación de parámetros
//                y simulación simple en medir()

package dominio;

import java.time.Instant;
import java.util.Random;

// Representa un sensor de suelo que puede medir y registrar eventos
public class SensorSuelo extends Dispositivo implements Medible, Registrable {

    private String tipoSonda;
    private String rangoPH;
    private final Random random = new Random();

    public SensorSuelo(String id, String nombre, String fabricante, int consumoW,
                       String tipoSonda, String rangoPH) {
        super(id, nombre, fabricante, consumoW);
        if (tipoSonda == null || tipoSonda.isBlank())
            throw new IllegalArgumentException("tipoSonda inválido");
        if (rangoPH == null || rangoPH.isBlank())
            throw new IllegalArgumentException("rangoPH inválido");
        this.tipoSonda = tipoSonda;
        this.rangoPH = rangoPH;
    }

    public String getTipoSonda() {
        return tipoSonda;
    }

    public String getRangoPH() {
        return rangoPH;
    }

    public void setTipoSonda(String tipoSonda) {
        if (tipoSonda == null || tipoSonda.isBlank())
            throw new IllegalArgumentException("tipoSonda inválido");
        this.tipoSonda = tipoSonda;
    }

    public void setRangoPH(String rangoPH) {
        if (rangoPH == null || rangoPH.isBlank())
            throw new IllegalArgumentException("rangoPH inválido");
        this.rangoPH = rangoPH;
    }
 
    // Simula una medición de pH entre 5.0 y 8.0 :D
    @Override
    public Medicion medir() {
        double valor = 5.0 + (random.nextDouble() * 3.0);
        return new Medicion(valor, "pH", Instant.now());
    }

    // Genera un reporte legible con el valor simulado actual
    @Override
    public String reportar() {
        Medicion medicion = medir();
        return "Sensor de Suelo [" + getNombre() + "] -> Valor: " + 
                String.format("%.2f", medicion.getValor()) + " " + medicion.getUnidad();
    }

    // Registra un evento interno (por ahora solo imprime una línea simbólica)
    @Override
    public void registrarEvento(String msg) {
        System.out.println("[LOG SensorSuelo] " + msg);
    }

    @Override
    public String toString() {
        return super.toString() + " | TipoSonda=" + tipoSonda + " | RangoPH=" + rangoPH;
    }
}
