// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Interfaz de acceso a datos para leer dispositivos desde una fuente
//              concreta como memoria archivos o base de datos
// Notas:
//  - Abstracción para permitir distintas implementaciones sin cambiar el servicio
//  - Métodos de consulta por id por nombre y obtención completa del catálogo
//
// Actualización: firma alineada al UML usando Optional para búsquedas por id

package repositorio;

import dominio.Dispositivo;

import java.util.List;
import java.util.Optional;

// Contrato de repositorio para dispositivos
public interface RepoDispositivo {

    // Devuelve la lista completa de dispositivos
    List<Dispositivo> findAll();

    // Busca por identificador único y devuelve Optional
    Optional<Dispositivo> findById(String id);

    // Busca por coincidencia de nombre parcial o exacta sin sensibilidad a mayúsculas :o
    List<Dispositivo> findByNombre(String nombre);
}
