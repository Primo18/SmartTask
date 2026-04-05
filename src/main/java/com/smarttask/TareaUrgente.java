package com.smarttask;

/**
 * Representa una tarea de tipo Urgente en el sistema SmartTask.
 * Hereda de {@link Tarea} y agrega el atributo de fecha límite.
 * Las tareas urgentes siempre se muestran con un indicador visual especial.
 *
 * @author SmartTask
 * @version 1.0.0
 */
public class TareaUrgente extends Tarea {

    /** Fecha límite para completar la tarea urgente */
    private String fechaLimite;

    /**
     * Constructor de TareaUrgente.
     *
     * @param id          identificador único de la tarea
     * @param nombre      nombre descriptivo de la tarea
     * @param prioridad   prioridad de la tarea (ALTA, MEDIA, BAJA)
     * @param fechaLimite fecha límite en formato DD/MM/AAAA
     */
    public TareaUrgente(int id, String nombre, String prioridad, String fechaLimite) {
        super(id, nombre, prioridad);
        this.fechaLimite = fechaLimite;
    }

    /**
     * Retorna la fecha límite de la tarea urgente.
     *
     * @return fecha límite como String
     */
    public String getFechaLimite() {
        return fechaLimite;
    }

    /**
     * Establece la fecha límite de la tarea urgente.
     *
     * @param fechaLimite nueva fecha límite en formato DD/MM/AAAA
     */
    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    /**
     * {@inheritDoc}
     *
     * @return "Urgente"
     */
    @Override
    public String obtenerTipo() {
        return "Urgente";
    }

    /**
     * {@inheritDoc}
     * Muestra en consola la información de la tarea urgente con su fecha límite.
     */
    @Override
    public void mostrarInfo() {
        System.out.println(toString());
    }

    /**
     * Retorna una representación en texto de la tarea urgente incluyendo la fecha límite.
     *
     * @return String con los datos de la tarea urgente
     */
    @Override
    public String toString() {
        return super.toString() + " | Fecha límite: " + fechaLimite;
    }
}
