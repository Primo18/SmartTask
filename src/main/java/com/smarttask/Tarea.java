package com.smarttask;

/**
 * Clase abstracta que representa una tarea en el sistema SmartTask.
 * Implementa la interfaz {@link Accionable} y aplica encapsulamiento
 * mediante atributos privados con getters y setters.
 *
 * @author SmartTask
 * @version 1.0.0
 */
public abstract class Tarea implements Accionable {

    /** Identificador único de la tarea */
    private int id;

    /** Nombre descriptivo de la tarea */
    private String nombre;

    /** Prioridad de la tarea: ALTA, MEDIA o BAJA */
    private String prioridad;

    /** Estado de completado de la tarea */
    private boolean completado;

    /**
     * Constructor de la clase Tarea.
     *
     * @param id        identificador único de la tarea
     * @param nombre    nombre descriptivo de la tarea
     * @param prioridad prioridad de la tarea (ALTA, MEDIA, BAJA)
     */
    public Tarea(int id, String nombre, String prioridad) {
        this.id = id;
        this.nombre = nombre;
        this.prioridad = prioridad.toUpperCase();
        this.completado = false;
    }

    // -------------------------
    // Getters y Setters
    // -------------------------

    /**
     * Retorna el identificador de la tarea.
     *
     * @return id de la tarea
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna el nombre de la tarea.
     *
     * @return nombre de la tarea
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la tarea.
     *
     * @param nombre nuevo nombre de la tarea
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna la prioridad de la tarea.
     *
     * @return prioridad (ALTA, MEDIA o BAJA)
     */
    public String getPrioridad() {
        return prioridad;
    }

    /**
     * Establece la prioridad de la tarea.
     *
     * @param prioridad nueva prioridad (ALTA, MEDIA o BAJA)
     */
    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad.toUpperCase();
    }

    /**
     * Indica si la tarea está completada.
     *
     * @return true si está completada, false en caso contrario
     */
    public boolean isCompletado() {
        return completado;
    }

    /**
     * Establece el estado de completado de la tarea.
     *
     * @param completado true para marcar como completada
     */
    public void setCompletado(boolean completado) {
        this.completado = completado;
    }

    // -------------------------
    // Implementación de Accionable
    // -------------------------

    /**
     * {@inheritDoc}
     * Marca la tarea como completada.
     */
    @Override
    public void completar() {
        this.completado = true;
    }

    /**
     * Retorna una representación en texto de la tarea.
     *
     * @return String con los datos de la tarea
     */
    @Override
    public String toString() {
        String estado = completado ? "[COMPLETADA]" : "[PENDIENTE] ";
        return String.format("ID: %d | %s | Tipo: %-8s | Prioridad: %-5s | %s",
                id, estado, obtenerTipo(), prioridad, nombre);
    }
}
