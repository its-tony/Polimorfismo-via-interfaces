// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Orquestador de casos de uso entre la vista y el servicio
//              expone operaciones de listado búsqueda y ordenamiento para la UI

// Actualización: se agregaron métodos de orden asc y desc por consumo

package controlador;

import dominio.Dispositivo;
import servicio.ServicioCatalogo;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

// Controlador de la aplicación
public class Controlador {

    private final ServicioCatalogo servicio;

    // Inyección del servicio requerido
    public Controlador(ServicioCatalogo servicio) {
        this.servicio = Objects.requireNonNull(servicio, "servicio no puede ser nulo");
    }

    // Lista todos los dispositivos
    public List<Dispositivo> listar() {
        return servicio.listar();
    }

    // Busca un dispositivo por id
    public Optional<Dispositivo> buscarPorId(String id) {
        if (id == null || id.isBlank()) return Optional.empty();
        return servicio.buscarPorId(id);
    }

    // Busca dispositivos por coincidencia de nombre
    public List<Dispositivo> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return List.of();
        return servicio.buscarPorNombre(nombre);
    }

    // Ordena por consumo ascendente
    public List<Dispositivo> ordenarPorConsumoAsc() {
        return servicio.ordenarPorConsumoAsc();
    }

    // Ordena por consumo descendente
    public List<Dispositivo> ordenarPorConsumoDesc() {
        return servicio.ordenarPorConsumoDesc();
    }

    // Ordena alfabéticamente por nombre
    public List<Dispositivo> ordenarPorNombre() {
        return servicio.ordenarPorNombre();
    }
}
