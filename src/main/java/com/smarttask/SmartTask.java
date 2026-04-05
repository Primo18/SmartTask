package com.smarttask;

import java.util.Scanner;

/**
 * Clase principal de la aplicación SmartTask.
 * Punto de entrada del programa; presenta un menú interactivo en consola
 * para que el usuario gestione sus tareas personales.
 *
 * <p>Funcionalidades disponibles:</p>
 * <ul>
 *   <li>Agregar tarea normal</li>
 *   <li>Agregar tarea urgente (con fecha límite)</li>
 *   <li>Listar todas las tareas</li>
 *   <li>Listar tareas activas</li>
 *   <li>Listar tareas completadas</li>
 *   <li>Marcar tarea como completada</li>
 *   <li>Eliminar tarea por ID</li>
 * </ul>
 *
 * @author SmartTask
 * @version 1.0.0
 */
public class SmartTask {

    /** Instancia del gestor que contiene la lógica de negocio */
    private static GestorTareas gestor = new GestorTareas();

    /** Scanner para leer la entrada del usuario por consola */
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Método principal: punto de entrada de la aplicación.
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║     Bienvenido a SmartTask   ║");
        System.out.println("╚══════════════════════════════╝");

        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    agregarTareaNormal();
                    break;
                case 2:
                    agregarTareaUrgente();
                    break;
                case 3:
                    System.out.println("\n--- Todas las tareas ---");
                    gestor.listarTareas();
                    break;
                case 4:
                    System.out.println("\n--- Tareas activas ---");
                    gestor.listarTareasActivas();
                    break;
                case 5:
                    System.out.println("\n--- Tareas completadas ---");
                    gestor.listarTareasCompletadas();
                    break;
                case 6:
                    completarTarea();
                    break;
                case 7:
                    eliminarTarea();
                    break;
                case 0:
                    System.out.println("\nHasta luego. ¡Que tengas un dia productivo!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }

        scanner.close();
    }

    /**
     * Imprime el menú principal en consola.
     */
    private static void mostrarMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MENU PRINCIPAL      │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. Agregar tarea normal    │");
        System.out.println("│  2. Agregar tarea urgente   │");
        System.out.println("│  3. Listar todas las tareas │");
        System.out.println("│  4. Listar tareas activas   │");
        System.out.println("│  5. Listar completadas      │");
        System.out.println("│  6. Marcar como completada  │");
        System.out.println("│  7. Eliminar tarea          │");
        System.out.println("│  0. Salir                   │");
        System.out.println("└─────────────────────────────┘");
        System.out.printf("  Total: %d tarea(s) | Activas: %d | Completadas: %d%n",
                gestor.cantidadTareas(),
                gestor.cantidadTareasActivas(),
                gestor.cantidadTareasCompletadas());
    }

    /**
     * Solicita al usuario los datos para agregar una tarea normal.
     */
    private static void agregarTareaNormal() {
        System.out.print("Nombre de la tarea: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        String prioridad = leerPrioridad();
        Tarea nueva = gestor.agregarTarea(nombre, prioridad);
        System.out.println("Tarea agregada: " + nueva);
    }

    /**
     * Solicita al usuario los datos para agregar una tarea urgente con fecha límite.
     */
    private static void agregarTareaUrgente() {
        System.out.print("Nombre de la tarea urgente: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        String prioridad = leerPrioridad();
        System.out.print("Fecha límite (DD/MM/AAAA): ");
        String fecha = scanner.nextLine().trim();
        Tarea nueva = gestor.agregarTareaUrgente(nombre, prioridad, fecha);
        System.out.println("Tarea urgente agregada: " + nueva);
    }

    /**
     * Solicita al usuario el ID de la tarea a marcar como completada.
     */
    private static void completarTarea() {
        int id = leerEntero("ID de la tarea a completar: ");
        if (gestor.marcarComoCompletada(id)) {
            System.out.println("Tarea ID " + id + " marcada como completada.");
        } else {
            System.out.println("No se encontró ninguna tarea con ID " + id + ".");
        }
    }

    /**
     * Solicita al usuario el ID de la tarea a eliminar.
     */
    private static void eliminarTarea() {
        int id = leerEntero("ID de la tarea a eliminar: ");
        if (gestor.eliminarTarea(id)) {
            System.out.println("Tarea ID " + id + " eliminada correctamente.");
        } else {
            System.out.println("No se encontró ninguna tarea con ID " + id + ".");
        }
    }

    /**
     * Solicita al usuario que ingrese la prioridad y la valida.
     *
     * @return prioridad válida: ALTA, MEDIA o BAJA
     */
    private static String leerPrioridad() {
        String prioridad;
        while (true) {
            System.out.print("Prioridad (ALTA / MEDIA / BAJA): ");
            prioridad = scanner.nextLine().trim().toUpperCase();
            if (prioridad.equals("ALTA") || prioridad.equals("MEDIA") || prioridad.equals("BAJA")) {
                break;
            }
            System.out.println("Prioridad no válida. Ingresa ALTA, MEDIA o BAJA.");
        }
        return prioridad;
    }

    /**
     * Lee un número entero desde la consola, validando la entrada.
     *
     * @param mensaje mensaje a mostrar al usuario
     * @return entero ingresado por el usuario
     */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Ingresa un número entero.");
            }
        }
    }
}
