// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Punto de entrada que arma dependencias ejecuta un menú por consola
//              y delega toda la interacción a la VistaConsola sin imprimir aquí
// Notas:
//  - Sin while(true) se usa un do-while controlado por opción del menú
//  - El repositorio en memoria provee un catálogo inicial de al menos 10 dispositivos
// Auxiliares: Kevin Villagran y Esteban Carcamo los mejores :D
// 
// Actualización: se agregó manejo seguro de entrada y rutas de ordenamiento y búsqueda
// POR FAVOR COMPILAR CON ESTE COMANDO: javac -encoding UTF-8 -d . *.java
package app;

import controlador.Controlador;
import repositorio.RepoDispositivoMem;
import servicio.ServicioCatalogo;
import vista.VistaConsola;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // arma dependencias
        var repo = new RepoDispositivoMem();          // datos en memoria
        var servicio = new ServicioCatalogo(repo);    // reglas de negocio
        var controlador = new Controlador(servicio);  // orquestación
        var vista = new VistaConsola(new Scanner(System.in)); // IO de consola

        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();

            switch (opcion) {
                case 1:
                    // listar todos
                    vista.mostrarListado(controlador.listar());
                    break;

                case 2:
                    // buscar por id
                    String id = vista.leerLinea("Ingresa ID: ");
                    controlador.buscarPorId(id)
                            .ifPresentOrElse(
                                    vista::mostrarDispositivo,
                                    () -> vista.mostrarMensaje("No se encontró dispositivo con id " + id)
                            );
                    break;

                case 3:
                    // buscar por nombre
                    String nombre = vista.leerLinea("Ingresa nombre o parte: ");
                    var encontrados = controlador.buscarPorNombre(nombre);
                    if (encontrados.isEmpty()) {
                        vista.mostrarMensaje("Sin resultados para " + nombre);
                    } else {
                        vista.mostrarListado(encontrados);
                    }
                    break;

                case 4:
                    // ordenar por consumo ascendente
                    vista.mostrarListado(controlador.ordenarPorConsumoAsc());
                    break;

                case 5:
                    // ordenar por consumo descendente
                    vista.mostrarListado(controlador.ordenarPorConsumoDesc());
                    break;

                case 6:
                    // ordenar por nombre
                    vista.mostrarListado(controlador.ordenarPorNombre());
                    break;

                case 0:
                    vista.mostrarMensaje("Saliendo del sistema");
                    break;

                default:
                    vista.mostrarMensaje("Opción inválida");
            }

        } while (opcion != 0);
    }
}
