// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Vista de consola responsable de toda la salida de texto y lectura básica de opciones
// Notas:
//  - Recibe por composición un Scanner para facilitar pruebas y evitar acoplamiento
//  - No contiene lógica de negocio solo formatea y muestra datos
//  - Métodos pensados para ser usados por Main y Controlador
// Auxiliares: Kevin Villagran y Esteban Carcamo los mejores :D
//
// Actualización: se agregaron utilidades de tabla simple y validación segura de entrada

package vista;

import dominio.Dispositivo;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class VistaConsola {

    private final Scanner in;

    public VistaConsola(Scanner in) {
        this.in = Objects.requireNonNull(in, "scanner no puede ser nulo");
    }

    // Muestra el menú principal
    public void mostrarMenu() {
        println("");
        println("==============================================");
        println("   Inventario de Dispositivos - Menú");
        println("==============================================");
        println("1) Listar todos");
        println("2) Buscar por ID");
        println("3) Buscar por nombre");
        println("4) Ordenar por consumo ascendente");
        println("5) Ordenar por consumo descendente");
        println("6) Ordenar por nombre");
        println("0) Salir");
        println("----------------------------------------------");
        print("Selecciona una opción: ");
    }

    // Lee opción numérica de forma segura
    public int leerOpcion() {
        try {
            int op = Integer.parseInt(in.nextLine().trim());
            return op;
        } catch (NumberFormatException ex) {
            return -1; // opción inválida
        }
    }

    // Muestra un listado tabular básico
    public void mostrarListado(List<Dispositivo> lista) {
        if (lista == null || lista.isEmpty()) {
            println("No hay dispositivos para mostrar");
            return;
        }
        println("");
        println("+---------------------------------------------------------------+");
        println("| ID    | Nombre                 | Fabricante        | ConsumoW |");
        println("+---------------------------------------------------------------+");
        for (Dispositivo d : lista) {
            println(String.format("| %-5s | %-22s | %-16s | %8d |",
                    d.getId(),
                    recortar(d.getNombre(), 22),
                    recortar(d.getFabricante(), 16),
                    d.getConsumoW()));
        }
        println("+---------------------------------------------------------------+");
    }

    // Muestra un único dispositivo en formato de ficha
    public void mostrarDispositivo(Dispositivo d) {
        if (d == null) {
            println("Dispositivo no encontrado");
            return;
        }
        println("");
        println("---------------------------------------------------------------");
        println("Detalle del dispositivo");
        println("---------------------------------------------------------------");
        println("ID         : " + d.getId());
        println("Nombre     : " + d.getNombre());
        println("Fabricante : " + d.getFabricante());
        println("Consumo    : " + d.getConsumoW() + "W");
        println("Resumen    : " + d.toString());
    }

    // Muestra un mensaje plano
    public void mostrarMensaje(String msg) {
        println(msg);
    }

    // Utilidad para pedir texto genérico
    public String leerLinea(String prompt) {
        print(prompt);
        return in.nextLine();
    }

    // Helpers de salida
    private void println(String s) { System.out.println(s); }
    private void print(String s) { System.out.print(s); }

    // Recorta una cadena a un ancho dado
    private String recortar(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        if (max <= 3) return s.substring(0, Math.max(0, max));
        return s.substring(0, max - 3) + "...";
    }
}
