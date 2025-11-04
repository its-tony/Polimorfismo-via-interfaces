// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Servicio de negocio que gestiona el catálogo de dispositivos
//              se encarga de la lógica de búsqueda ordenación y filtrado
//
// Actualización: se añadieron métodos de ordenamiento y manejo de excepciones
//                sin modificar la firma del repositorio

package servicio;

import dominio.Dispositivo;
import repositorio.RepoDispositivo;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Servicio que maneja la lógica de negocio del catálogo de dispositivos
public class ServicioCatalogo {

    private final RepoDispositivo repo;

    // Recibe el repositorio por inyección de dependencia
    public ServicioCatalogo(RepoDispositivo repo) {
        this.repo = repo;
    }

    // Devuelve todos los dispositivos disponibles
    public List<Dispositivo> listar() {
        return repo.findAll();
    }

    // Busca un dispositivo por su identificador
    public Optional<Dispositivo> buscarPorId(String id) {
        return repo.findById(id);
    }

    // Busca dispositivos por coincidencia parcial de nombre
    public List<Dispositivo> buscarPorNombre(String nombre) {
        return repo.findByNombre(nombre);
    }

    // Devuelve lista ordenada por consumo ascendente
    public List<Dispositivo> ordenarPorConsumoAsc() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingInt(Dispositivo::getConsumoW))
                .collect(Collectors.toList());
    }

    // Devuelve lista ordenada por consumo descendente
    public List<Dispositivo> ordenarPorConsumoDesc() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingInt(Dispositivo::getConsumoW).reversed())
                .collect(Collectors.toList());
    }

    // Devuelve lista ordenada alfabéticamente por nombre
    public List<Dispositivo> ordenarPorNombre() {
        return repo.findAll().stream()
                .sorted(Comparator.comparing(Dispositivo::getNombre, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }
}
