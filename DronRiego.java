// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Clase concreta que representa un dron de riego capaz de ejecutar
//              acciones como rociar agua iniciar parada emergencia y registrar eventos
// Notas:
//  - Hereda de Dispositivo e implementa Accionable y Registrable
//  - Mantiene una bitácora interna sin imprimir en consola
//  - Valida comandos y reporta éxito o fallo como boolean
// Actualización: agrega bitácora interna y validación de parámetros del ctor
//                evitando cualquier salida de texto desde esta clase

package dominio;

import java.util.ArrayList;
import java.util.List;

// Representa un dron orientado a riego con depósito y boquillas
public class DronRiego extends Dispositivo implements Accionable, Registrable {

    private double capacidadL;         // capacidad del tanque en litros
    private int boquillas;             // cantidad de boquillas de riego
    private final List<String> bitacora = new ArrayList<>(); // registro interno

    public DronRiego(String id, String nombre, String fabricante, int consumoW,
                     double capacidadL, int boquillas) {
        super(id, nombre, fabricante, consumoW);
        if (capacidadL <= 0)
            throw new IllegalArgumentException("capacidadL debe ser > 0");
        if (boquillas <= 0)
            throw new IllegalArgumentException("boquillas debe ser > 0");
        this.capacidadL = capacidadL;
        this.boquillas = boquillas;
        registrarEvento("dron listo para operar");
    }

    public double getCapacidadL() { return capacidadL; }
    public int getBoquillas() { return boquillas; }

    public void setCapacidadL(double capacidadL) {
        if (capacidadL <= 0)
            throw new IllegalArgumentException("capacidadL debe ser > 0");
        this.capacidadL = capacidadL;
        registrarEvento("capacidad actualizada a " + capacidadL + " L");
    }

    public void setBoquillas(int boquillas) {
        if (boquillas <= 0)
            throw new IllegalArgumentException("boquillas debe ser > 0");
        this.boquillas = boquillas;
        registrarEvento("boquillas actualizadas a " + boquillas);
    }

    // Ejecuta una acción basada en un comando simple
    // comandos soportados: "rociar", "iniciar", "parar", "emergencia"
    @Override
    public boolean ejecutarAccion(String cmd) {
        if (cmd == null || cmd.isBlank()) {
            registrarEvento("comando inválido");
            return false;
        }
        String c = cmd.trim().toLowerCase();

        switch (c) {
            case "iniciar":
                registrarEvento("motores iniciados");
                return true;
            case "rociar":
                if (capacidadL > 0 && boquillas > 0) {
                    registrarEvento("rociado activado con " + boquillas + " boquillas");
                    return true;
                } else {
                    registrarEvento("no se puede rociar sin capacidad o boquillas");
                    return false;
                }
            case "parar":
                registrarEvento("motores detenidos");
                return true;
            case "emergencia":
                registrarEvento("parada de emergencia activada");
                return true;
            default:
                registrarEvento("comando no reconocido: " + cmd);
                return false;
        }
    }

    // Guarda el mensaje en la bitácora interna sin imprimir
    @Override
    public void registrarEvento(String msg) {
        if (msg != null && !msg.isBlank()) {
            bitacora.add(msg);
        }
    }

    // Exposición opcional de la bitácora para depuración o vista
    public List<String> getBitacora() {
        return new ArrayList<>(bitacora); // copia defensiva
    }

    @Override
    public String toString() {
        return super.toString() +
               " | Capacidad=" + capacidadL + "L" +
               " | Boquillas=" + boquillas;
    }
}
