package com.smarttask;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona la lógica principal del sistema SmartTask.
 * Permite agregar, listar, marcar como completadas y eliminar tareas.
 * Aplica el principio de responsabilidad única: solo gestiona tareas.
 *
 * @author SmartTask
 * @version 1.0.0
 */
public class GestorTareas {

    /** Lista interna de todas las tareas del sistema */
    private List<Tarea> tareas;

    /** Contador para asignar IDs únicos y auto-incrementales */
    private int contadorId;

    /**
     * Constructor de GestorTareas. Inicializa la lista vacía y el contador en 1.
     */
    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.contadorId = 1;
    }

    // -------------------------
    // Métodos de gestión
    // -------------------------

    /**
     * Agrega una nueva tarea normal al sistema.
     *
     * @param nombre    nombre de la tarea
     * @param prioridad prioridad de la tarea (ALTA, MEDIA, BAJA)
     * @return la tarea creada
     */
    public Tarea agregarTarea(String nombre, String prioridad) {
        Tarea tarea = new TareaNormal(contadorId++, nombre, prioridad);
        tareas.add(tarea);
        return tarea;
    }

    /**
     * Agrega una nueva tarea urgente al sistema.
     *
     * @param nombre      nombre de la tarea
     * @param prioridad   prioridad de la tarea (ALTA, MEDIA, BAJA)
     * @param fechaLimite fecha límite en formato DD/MM/AAAA
     * @return la tarea urgente creada
     */
    public Tarea agregarTareaUrgente(String nombre, String prioridad, String fechaLimite) {
        Tarea tarea = new TareaUrgente(contadorId++, nombre, prioridad, fechaLimite);
        tareas.add(tarea);
        return tarea;
    }

    /**
     * Lista todas las tareas del sistema (activas y completadas).
     * Usa polimorfismo: llama a {@code mostrarInfo()} de cada subclase.
     */
    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("  No hay tareas registradas.");
            return;
        }
        for (Tarea t : tareas) {
            t.mostrarInfo();
        }
    }

    /**
     * Lista únicamente las tareas que aún no han sido completadas.
     */
    public void listarTareasActivas() {
        boolean hayActivas = false;
        for (Tarea t : tareas) {
            if (!t.isCompletado()) {
                t.mostrarInfo();
                hayActivas = true;
            }
        }
        if (!hayActivas) {
            System.out.println("  No hay tareas activas.");
        }
    }

    /**
     * Lista únicamente las tareas que ya han sido completadas.
     */
    public void listarTareasCompletadas() {
        boolean hayCompletadas = false;
        for (Tarea t : tareas) {
            if (t.isCompletado()) {
                t.mostrarInfo();
                hayCompletadas = true;
            }
        }
        if (!hayCompletadas) {
            System.out.println("  No hay tareas completadas.");
        }
    }

    /**
     * Marca como completada la tarea con el ID especificado.
     *
     * @param id identificador de la tarea a completar
     * @return true si se encontró y completó la tarea, false si no existe
     */
    public boolean marcarComoCompletada(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                t.completar();
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina la tarea con el ID especificado del sistema.
     *
     * @param id identificador de la tarea a eliminar
     * @return true si se encontró y eliminó la tarea, false si no existe
     */
    public boolean eliminarTarea(int id) {
        return tareas.removeIf(t -> t.getId() == id);
    }

    /**
     * Busca una tarea por su ID.
     *
     * @param id identificador de la tarea a buscar
     * @return la tarea encontrada, o null si no existe
     */
    public Tarea buscarPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    /**
     * Retorna la cantidad total de tareas en el sistema.
     *
     * @return número total de tareas
     */
    public int cantidadTareas() {
        return tareas.size();
    }

    /**
     * Retorna la cantidad de tareas activas (no completadas).
     *
     * @return número de tareas activas
     */
    public int cantidadTareasActivas() {
        int count = 0;
        for (Tarea t : tareas) {
            if (!t.isCompletado()) count++;
        }
        return count;
    }

    /**
     * Retorna la cantidad de tareas completadas.
     *
     * @return número de tareas completadas
     */
    public int cantidadTareasCompletadas() {
        int count = 0;
        for (Tarea t : tareas) {
            if (t.isCompletado()) count++;
        }
        return count;
    }

    /**
     * Retorna la lista interna de tareas (uso interno y para tests).
     *
     * @return lista de tareas
     */
    public List<Tarea> getTareas() {
        return tareas;
    }
}
