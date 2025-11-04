// Autor: Antony Portillo
// Proyecto: Inventario de Dispositivos     
// Descripción: Contrato para dispositivos capaces de ejecutar una acción
//              como encender válvulas rociar agua mover motores etc
// Notas:
//  - Implementado por DronRiego u otros dispositivos activos
//  - Las acciones se expresan como comandos en texto libre
//  - Retorna boolean según éxito o fallo de la acción

package dominio;

// Contrato para cualquier dispositivo que pueda ejecutar acciones
public interface Accionable {

    // Ejecuta una acción según el comando recibido
    // Retorna true si la acción se completó correctamente o false si falló
    boolean ejecutarAccion(String cmd);
}
