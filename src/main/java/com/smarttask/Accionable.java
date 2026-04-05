package com.smarttask;

/**
 * Interfaz que define las operaciones comunes para cualquier tipo de tarea.
 * Aplica el principio de responsabilidad única y bajo acoplamiento.
 *
 * @author SmartTask
 * @version 1.0.0
 */
public interface Accionable {

    /**
     * Muestra la información detallada de la tarea en consola.
     */
    void mostrarInfo();

    /**
     * Marca la tarea como completada.
     */
    void completar();

    /**
     * Retorna el tipo de tarea (Normal, Urgente, etc.).
     *
     * @return String con el tipo de tarea
     */
    String obtenerTipo();
}
