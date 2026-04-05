package com.smarttask;

/**
 * Representa una tarea de tipo Normal en el sistema SmartTask.
 * Hereda de {@link Tarea} e implementa su comportamiento específico.
 *
 * @author SmartTask
 * @version 1.0.0
 */
public class TareaNormal extends Tarea {

    /**
     * Constructor de TareaNormal.
     *
     * @param id        identificador único de la tarea
     * @param nombre    nombre descriptivo de la tarea
     * @param prioridad prioridad de la tarea (ALTA, MEDIA, BAJA)
     */
    public TareaNormal(int id, String nombre, String prioridad) {
        super(id, nombre, prioridad);
    }

    /**
     * {@inheritDoc}
     *
     * @return "Normal"
     */
    @Override
    public String obtenerTipo() {
        return "Normal";
    }

    /**
     * {@inheritDoc}
     * Muestra en consola la información de la tarea normal.
     */
    @Override
    public void mostrarInfo() {
        System.out.println(toString());
    }
}
