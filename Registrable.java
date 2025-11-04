// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos 
// Descripción: Contrato para dispositivos que pueden registrar eventos
//              o guardar un log interno de sus acciones o mediciones
// Notas:
//  - Implementado por todas las clases concretas SensorSuelo EstacionMeteo DronRiego y DronMonitoreo
//  - Su propósito es dejar trazabilidad o auditoría interna sin imprimir en consola
//  - La vista o el servicio pueden consultar estos registros si se desea
// Actualización: interfaz simple alineada al UML sin cambios

package dominio;

// Contrato para dispositivos que pueden registrar o almacenar mensajes de evento
public interface Registrable {

    // Registra un evento interno o mensaje de actividad del dispositivo
    void registrarEvento(String msg);
}
