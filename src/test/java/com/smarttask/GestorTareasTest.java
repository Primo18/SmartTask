package com.smarttask;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas unitarias para {@link GestorTareas} con JUnit 5.
 * Cubre todas las funcionalidades principales del gestor de tareas
 * para asegurar una cobertura mínima del 80% del código base.
 *
 * @author SmartTask
 * @version 1.0.0
 */
@DisplayName("Pruebas del GestorTareas")
class GestorTareasTest {

    /** Instancia del gestor reutilizada en cada test */
    private GestorTareas gestor;

    /**
     * Inicializa un GestorTareas limpio antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        gestor = new GestorTareas();
    }

    // -------------------------
    // agregarTarea
    // -------------------------

    @Test
    @DisplayName("agregarTarea: crea una tarea con los datos correctos")
    void testAgregarTarea_creaCorrectamente() {
        Tarea t = gestor.agregarTarea("Estudiar Java", "ALTA");

        assertNotNull(t);
        assertEquals("Estudiar Java", t.getNombre());
        assertEquals("ALTA", t.getPrioridad());
        assertFalse(t.isCompletado());
        assertEquals(1, t.getId());
    }

    @Test
    @DisplayName("agregarTarea: incrementa el contador de tareas")
    void testAgregarTarea_incrementaCantidad() {
        gestor.agregarTarea("Tarea 1", "MEDIA");
        gestor.agregarTarea("Tarea 2", "BAJA");

        assertEquals(2, gestor.cantidadTareas());
    }

    @Test
    @DisplayName("agregarTarea: asigna IDs únicos y consecutivos")
    void testAgregarTarea_idsUnicos() {
        Tarea t1 = gestor.agregarTarea("Primera", "ALTA");
        Tarea t2 = gestor.agregarTarea("Segunda", "MEDIA");

        assertNotEquals(t1.getId(), t2.getId());
        assertEquals(1, t1.getId());
        assertEquals(2, t2.getId());
    }

    @Test
    @DisplayName("agregarTarea: la tarea es de tipo TareaNormal")
    void testAgregarTarea_esTareaNormal() {
        Tarea t = gestor.agregarTarea("Normal", "BAJA");
        assertInstanceOf(TareaNormal.class, t);
        assertEquals("Normal", t.obtenerTipo());
    }

    // -------------------------
    // agregarTareaUrgente
    // -------------------------

    @Test
    @DisplayName("agregarTareaUrgente: crea la tarea con fecha límite")
    void testAgregarTareaUrgente_creaCorrectamente() {
        Tarea t = gestor.agregarTareaUrgente("Entregar informe", "ALTA", "10/04/2026");

        assertNotNull(t);
        assertInstanceOf(TareaUrgente.class, t);
        assertEquals("Urgente", t.obtenerTipo());

        TareaUrgente tu = (TareaUrgente) t;
        assertEquals("10/04/2026", tu.getFechaLimite());
    }

    // -------------------------
    // listarTareas
    // -------------------------

    @Test
    @DisplayName("listarTareas: sin tareas, lista vacía no lanza excepción")
    void testListarTareas_sinTareas() {
        assertDoesNotThrow(() -> gestor.listarTareas());
    }

    @Test
    @DisplayName("listarTareas: retorna todas las tareas registradas")
    void testListarTareas_conTareas() {
        gestor.agregarTarea("T1", "ALTA");
        gestor.agregarTarea("T2", "MEDIA");

        List<Tarea> lista = gestor.getTareas();
        assertEquals(2, lista.size());
    }

    // -------------------------
    // marcarComoCompletada
    // -------------------------

    @Test
    @DisplayName("marcarComoCompletada: cambia el estado a completado")
    void testMarcarComoCompletada_cambia_estado() {
        Tarea t = gestor.agregarTarea("Revisar código", "MEDIA");
        assertFalse(t.isCompletado());

        boolean resultado = gestor.marcarComoCompletada(t.getId());

        assertTrue(resultado);
        assertTrue(t.isCompletado());
    }

    @Test
    @DisplayName("marcarComoCompletada: retorna false si el ID no existe")
    void testMarcarComoCompletada_idInexistente() {
        boolean resultado = gestor.marcarComoCompletada(999);
        assertFalse(resultado);
    }

    @Test
    @DisplayName("marcarComoCompletada: actualiza contadores activas/completadas")
    void testMarcarComoCompletada_actualizaContadores() {
        gestor.agregarTarea("T1", "ALTA");
        gestor.agregarTarea("T2", "BAJA");

        assertEquals(2, gestor.cantidadTareasActivas());
        assertEquals(0, gestor.cantidadTareasCompletadas());

        gestor.marcarComoCompletada(1);

        assertEquals(1, gestor.cantidadTareasActivas());
        assertEquals(1, gestor.cantidadTareasCompletadas());
    }

    // -------------------------
    // eliminarTarea
    // -------------------------

    @Test
    @DisplayName("eliminarTarea: reduce la cantidad total de tareas")
    void testEliminarTarea_reduceCantidad() {
        Tarea t = gestor.agregarTarea("Borrar esta", "BAJA");
        assertEquals(1, gestor.cantidadTareas());

        boolean resultado = gestor.eliminarTarea(t.getId());

        assertTrue(resultado);
        assertEquals(0, gestor.cantidadTareas());
    }

    @Test
    @DisplayName("eliminarTarea: retorna false si el ID no existe")
    void testEliminarTarea_idInexistente() {
        boolean resultado = gestor.eliminarTarea(999);
        assertFalse(resultado);
    }

    @Test
    @DisplayName("eliminarTarea: la tarea ya no es accesible tras eliminarse")
    void testEliminarTarea_tareaNoEncontrable() {
        Tarea t = gestor.agregarTarea("A eliminar", "MEDIA");
        gestor.eliminarTarea(t.getId());

        assertNull(gestor.buscarPorId(t.getId()));
    }

    // -------------------------
    // buscarPorId
    // -------------------------

    @Test
    @DisplayName("buscarPorId: retorna la tarea correcta")
    void testBuscarPorId_encuentraTarea() {
        gestor.agregarTarea("Primera", "ALTA");
        Tarea t2 = gestor.agregarTarea("Segunda", "MEDIA");

        Tarea encontrada = gestor.buscarPorId(t2.getId());

        assertNotNull(encontrada);
        assertEquals("Segunda", encontrada.getNombre());
    }

    @Test
    @DisplayName("buscarPorId: retorna null si no existe")
    void testBuscarPorId_noExiste() {
        assertNull(gestor.buscarPorId(50));
    }

    // -------------------------
    // Contadores
    // -------------------------

    @Test
    @DisplayName("cantidadTareas: retorna 0 en gestor vacío")
    void testCantidadTareas_inicialCero() {
        assertEquals(0, gestor.cantidadTareas());
    }

    @Test
    @DisplayName("cantidadTareasActivas/Completadas: correctas tras múltiples operaciones")
    void testContadores_multipleOperaciones() {
        gestor.agregarTarea("A", "ALTA");
        gestor.agregarTarea("B", "MEDIA");
        gestor.agregarTarea("C", "BAJA");

        gestor.marcarComoCompletada(1);
        gestor.marcarComoCompletada(2);

        assertEquals(3, gestor.cantidadTareas());
        assertEquals(1, gestor.cantidadTareasActivas());
        assertEquals(2, gestor.cantidadTareasCompletadas());
    }

    // -------------------------
    // Polimorfismo
    // -------------------------

    @Test
    @DisplayName("Polimorfismo: mostrarInfo no lanza excepción en TareaNormal y TareaUrgente")
    void testPolimorfismo_mostrarInfo() {
        Tarea normal = new TareaNormal(1, "Normal", "MEDIA");
        Tarea urgente = new TareaUrgente(2, "Urgente", "ALTA", "15/04/2026");

        assertDoesNotThrow(normal::mostrarInfo);
        assertDoesNotThrow(urgente::mostrarInfo);
    }

    @Test
    @DisplayName("Polimorfismo: completar() funciona en ambos tipos de tarea")
    void testPolimorfismo_completar() {
        Tarea normal = new TareaNormal(1, "Normal", "BAJA");
        Tarea urgente = new TareaUrgente(2, "Urgente", "ALTA", "20/04/2026");

        normal.completar();
        urgente.completar();

        assertTrue(normal.isCompletado());
        assertTrue(urgente.isCompletado());
    }
}
