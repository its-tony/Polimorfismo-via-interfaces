// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos 
// Descripción: Contrato para dispositivos capaces de realizar una medición y generar un reporte simple
// Notas:
//  - Se usa en SensorSuelo EstacionMeteo y DronMonitoreo
//  - Retorna Medicion como resultado de medir y String como salida legible en reportar
//
// Actualización: interfaz alineada al UML sin cambios de firma

package dominio;

// Contrato para cualquier dispositivo que pueda medir y reportar
public interface Medible {

    // Ejecuta una lectura y devuelve el valor medido con su unidad y timestamp
    Medicion medir();

    // Devuelve una representación legible de la última medición o del estado medible actual
    String reportar();
}
