# Pantallas de Funcionamiento - SmartTask v1.0.0

## 📸 Cómo generar las capturas de pantalla

### Opción 1: Ejecutar directamente desde JAR

```bash
cd entregables/ejecutable/
java -jar SmartTask.jar
```

### Opción 2: Desde Maven (en la raíz del proyecto)

```bash
mvn compile exec:java -Dexec.mainClass="com.smarttask.SmartTask"
```

---

## 🎬 Flujo de Prueba Recomendado

### Paso 1: Agregar Tarea Normal
```
Selecciona una opción: 1
Nombre de la tarea: Estudiar Java
Prioridad (ALTA / MEDIA / BAJA): ALTA
```
**Captura:** Mostrar el mensaje "Tarea agregada: ID: 1..."

---

### Paso 2: Agregar Tarea Urgente
```
Selecciona una opción: 2
Nombre de la tarea urgente: Entregar proyecto
Prioridad (ALTA / MEDIA / BAJA): ALTA
Fecha límite (DD/MM/AAAA): 10/04/2026
```
**Captura:** Mostrar el mensaje "Tarea urgente agregada: ID: 2..."

---

### Paso 3: Agregar otra Tarea Urgente
```
Selecciona una opción: 2
Nombre de la tarea urgente: Revisar código
Prioridad (ALTA / MEDIA / BAJA): MEDIA
Fecha límite (DD/MM/AAAA): 05/04/2026
```
**Captura:** Mostrar confirmación de creación

---

### Paso 4: Listar Todas las Tareas
```
Selecciona una opción: 3
```
**Captura:** Mostrar las 3 tareas con formato:
```
--- Todas las tareas ---
ID: 1 | [PENDIENTE]  | Tipo: Normal   | Prioridad: ALTA  | Estudiar Java
ID: 2 | [PENDIENTE]  | Tipo: Urgente  | Prioridad: ALTA  | Entregar proyecto | Fecha límite: 10/04/2026
ID: 3 | [PENDIENTE]  | Tipo: Urgente  | Prioridad: MEDIA | Revisar código | Fecha límite: 05/04/2026
```

---

### Paso 5: Listar Tareas Activas
```
Selecciona una opción: 4
```
**Captura:** Mostrar las 3 tareas activas

---

### Paso 6: Marcar Tarea como Completada
```
Selecciona una opción: 6
ID de la tarea a completar: 1
```
**Captura:** Mostrar "Tarea ID 1 marcada como completada."

---

### Paso 7: Listar Todas nuevamente (mostrar cambio)
```
Selecciona una opción: 3
```
**Captura:** Mostrar que ID 1 está [COMPLETADA]
```
--- Todas las tareas ---
ID: 1 | [COMPLETADA] | Tipo: Normal   | Prioridad: ALTA  | Estudiar Java
ID: 2 | [PENDIENTE]  | Tipo: Urgente  | Prioridad: ALTA  | Entregar proyecto | Fecha límite: 10/04/2026
ID: 3 | [PENDIENTE]  | Tipo: Urgente  | Prioridad: MEDIA | Revisar código | Fecha límite: 05/04/2026
```

---

### Paso 8: Listar Tareas Completadas
```
Selecciona una opción: 5
```
**Captura:** Mostrar solo la tarea completada (ID 1)

---

### Paso 9: Eliminar Tarea
```
Selecciona una opción: 7
ID de la tarea a eliminar: 2
```
**Captura:** Mostrar "Tarea ID 2 eliminada correctamente."

---

### Paso 10: Listar Finales (2 tareas restantes)
```
Selecciona una opción: 3
```
**Captura:** Mostrar solo 2 tareas (ID 1 completada, ID 3 pendiente)

---

### Paso 11: Salir
```
Selecciona una opción: 0
```
**Captura:** Mostrar "Hasta luego. ¡Que tengas un dia productivo!"

---

## 📊 Pantallas Clave a Capturar

| Pantalla | Número | Descripción |
|----------|--------|-------------|
| 1 | Inicial | Banner de bienvenida |
| 2 | Menú | Opciones principales |
| 3 | Crear Normal | Confirmación de tarea normal |
| 4 | Crear Urgente | Confirmación de tarea urgente |
| 5 | Listar Todas | 3 tareas con diferente estado/tipo |
| 6 | Listar Activas | 2 tareas activas |
| 7 | Listar Completadas | 1 tarea completada |
| 8 | Marcar Completada | Mensaje de confirmación |
| 9 | Eliminar | Mensaje de eliminación |
| 10 | Salida | Mensaje de cierre |

---

## ✅ Checklist de Pantallas

Asegúrate de capturar:

- [ ] Menú principal con contador de tareas
- [ ] Agregar tarea normal (confirmación)
- [ ] Agregar tarea urgente con fecha (confirmación)
- [ ] Listar todas las tareas (múltiples tipos)
- [ ] Listar tareas activas (filtrado correcto)
- [ ] Listar tareas completadas (cambio de estado)
- [ ] Marcar como completada (cambio visible)
- [ ] Eliminar tarea (reducción de cantidad)
- [ ] Validación de entrada (ej: prioridad inválida)
- [ ] Mensaje de salida

---

## 💡 Sugerencias Adicionales

### Captura de Pantalla en Windows
```bash
# Puedes usar Print Screen o
# Windows + Shift + S para captura de ventana
```

### Para documentar mejor
- Ejecuta la app en una terminal clara
- Toma capturas con buen contraste
- Incluye el prompt de comando visible
- Nómbralas: `01-menu.png`, `02-agregar_normal.png`, etc.

---

## 📁 Estructura recomendada en carpeta pantallas

```
entregables/pantallas/
├── 01-menu-principal.png
├── 02-agregar-tarea-normal.png
├── 03-agregar-tarea-urgente.png
├── 04-listar-todas.png
├── 05-listar-activas.png
├── 06-listar-completadas.png
├── 07-marcar-completada.png
├── 08-eliminar-tarea.png
├── 09-validacion.png
└── 10-salida.png
```

---

*Genera estas pantallas ejecutando la app y siguiendo el flujo arriba descrito.*
