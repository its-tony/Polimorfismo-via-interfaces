// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos
// Descripción: Implementación en memoria del repositorio de dispositivos
//              mantiene una lista predefinida de objetos simulando un catálogo
// Notas:
//  - Usa una lista en memoria como fuente de datos inicial
//  - Permite buscar por id nombre o listar todos los dispositivos
//
// Actualización: se agregó método de inicialización del catálogo
//                alineado con el UML y uso de Optional en búsquedas

package repositorio;

import dominio.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Repositorio en memoria que contiene todos los dispositivos
public class RepoDispositivoMem implements RepoDispositivo {

    private final List<Dispositivo> data = new ArrayList<>();

    // Constructor carga los dispositivos de ejemplo
    public RepoDispositivoMem() {
        inicializarCatalogo();
    }

    // Inicializa el catálogo con algunos dispositivos simulados
    private void inicializarCatalogo() {
        data.add(new SensorSuelo("S1", "Sensor Norte", "AgroTech", 10, "pH", "5.0 - 8.0"));
        data.add(new SensorSuelo("S2", "Sensor Sur", "AgroTech", 9, "Humedad", "20% - 90%"));
        data.add(new EstacionMeteo("E1", "Meteo Central", "MeteoCorp", 25, true, true));
        data.add(new EstacionMeteo("E2", "Meteo Norte", "MeteoCorp", 20, false, true));
        data.add(new DronRiego("D1", "AquaFly", "SkyFarm", 50, 30.0, 4));
        data.add(new DronRiego("D2", "HydroBee", "SkyFarm", 60, 40.0, 6));
        data.add(new DronMonitoreo("DM1", "VigilantEye", "SkyFarm", 45, true, 120));
        data.add(new DronMonitoreo("DM2", "EcoScan", "SkyFarm", 40, false, 100));
        data.add(new SensorSuelo("S3", "Sensor Este", "AgroTech", 8, "Temperatura", "10°C - 40°C"));
        data.add(new EstacionMeteo("E3", "Meteo Oeste", "MeteoCorp", 30, true, false));
    }

    // Devuelve lista completa de dispositivos
    @Override
    public List<Dispositivo> findAll() {
        return new ArrayList<>(data);
    }

    // Busca un dispositivo por id
    @Override
    public Optional<Dispositivo> findById(String id) {
        if (id == null || id.isBlank()) return Optional.empty();
        return data.stream()
                .filter(d -> d.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    // Busca dispositivos por coincidencia parcial de nombre
    @Override
    public List<Dispositivo> findByNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return new ArrayList<>();
        String buscado = nombre.toLowerCase();
        return data.stream()
                .filter(d -> d.getNombre().toLowerCase().contains(buscado))
                .collect(Collectors.toList());
    }
}
