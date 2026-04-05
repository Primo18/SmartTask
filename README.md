# SmartTask

Una aplicación de consola en Java para gestionar tareas personales de forma sencilla y eficiente.

![Java](https://img.shields.io/badge/Java-11+-orange?logo=java)
![Maven](https://img.shields.io/badge/Maven-3.9+-blue?logo=apache-maven)
![JUnit5](https://img.shields.io/badge/JUnit5-5.10+-green?logo=junit5)
![License](https://img.shields.io/badge/License-MIT-blue)

## 📋 Descripción

**SmartTask** es un proyecto educativo desarrollado como evaluación del Módulo 4: Fundamentos de Programación en Java del Bootcamp Talento Digital by Alkemy.

La aplicación permite a estudiantes y trabajadores gestionar sus tareas diarias desde la consola, integrando conceptos fundamentales de Java como:

- Programación Orientada a Objetos (POO)
- Encapsulamiento y abstracción
- Herencia y polimorfismo
- Interfaces y clases abstractas
- Pruebas unitarias con JUnit5
- Documentación con JavaDoc

## ✨ Características

- ✅ Agregar tareas (tipo Normal y Urgente)
- ✅ Listar todas las tareas, activas o completadas
- ✅ Marcar tareas como completadas
- ✅ Eliminar tareas por ID
- ✅ Menú interactivo en consola
- ✅ Validación de entrada del usuario
- ✅ Gestión automática de IDs
- ✅ Arquitectura modular y escalable

## 🛠️ Requisitos

- **Java** 11 o superior
- **Maven** 3.6 o superior
- **JUnit5** (incluido en `pom.xml`)

## 📦 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/SmartTask.git
cd SmartTask
```

### 2. Compilar el proyecto

```bash
mvn clean compile
```

### 3. Ejecutar tests

```bash
mvn test
```

### 4. Generar JAR ejecutable

```bash
mvn package
```

## 🚀 Uso

### Opción 1: Ejecutar JAR

```bash
java -jar target/SmartTask.jar
```

### Opción 2: Ejecutar desde Maven

```bash
mvn compile exec:java -Dexec.mainClass="com.smarttask.SmartTask"
```

### Menú interactivo

Una vez iniciada la aplicación, verás:

```
╔══════════════════════════════╗
║     Bienvenido a SmartTask   ║
╚══════════════════════════════╝

┌─────────────────────────────┐
│         MENU PRINCIPAL      │
├─────────────────────────────┤
│  1. Agregar tarea normal    │
│  2. Agregar tarea urgente   │
│  3. Listar todas las tareas │
│  4. Listar tareas activas   │
│  5. Listar completadas      │
│  6. Marcar como completada  │
│  7. Eliminar tarea          │
│  0. Salir                   │
└─────────────────────────────┘
```

### Ejemplo de uso

```
Selecciona una opción: 1
Nombre de la tarea: Estudiar Java
Prioridad (ALTA / MEDIA / BAJA): ALTA
Tarea agregada: ID: 1 | [PENDIENTE]  | Tipo: Normal   | Prioridad: ALTA  | Estudiar Java

Selecciona una opción: 2
Nombre de la tarea urgente: Entregar informe
Prioridad (ALTA / MEDIA / BAJA): ALTA
Fecha límite (DD/MM/AAAA): 10/04/2026
Tarea urgente agregada: ID: 2 | [PENDIENTE]  | Tipo: Urgente  | Prioridad: ALTA  | Entregar informe | Fecha límite: 10/04/2026

Selecciona una opción: 3
--- Todas las tareas ---
ID: 1 | [PENDIENTE]  | Tipo: Normal   | Prioridad: ALTA  | Estudiar Java
ID: 2 | [PENDIENTE]  | Tipo: Urgente  | Prioridad: ALTA  | Entregar informe | Fecha límite: 10/04/2026

Selecciona una opción: 6
ID de la tarea a completar: 1
Tarea ID 1 marcada como completada.

Selecciona una opción: 0
Hasta luego. ¡Que tengas un dia productivo!
```

## 📁 Estructura del Proyecto

```
SmartTask/
├── pom.xml                              # Configuración Maven
├── README.md                            # Este archivo
├── src/
│   ├── main/
│   │   └── java/com/smarttask/
│   │       ├── Accionable.java         # Interfaz para operaciones
│   │       ├── Tarea.java              # Clase abstracta base
│   │       ├── TareaNormal.java        # Subtipo: tarea normal
│   │       ├── TareaUrgente.java       # Subtipo: tarea urgente
│   │       ├── GestorTareas.java       # Lógica de negocio
│   │       └── SmartTask.java          # Punto de entrada (main)
│   └── test/
│       └── java/com/smarttask/
│           └── GestorTareasTest.java   # Suite de tests JUnit5
└── target/
    └── SmartTask.jar                   # JAR ejecutable
```

## 🏗️ Arquitectura

### Diagrama de clases

```
┌─────────────────────┐
│   Accionable        │ ◄── Interfaz
├─────────────────────┤
│ + mostrarInfo()     │
│ + completar()       │
│ + obtenerTipo()     │
└──────────┬──────────┘
           △
           │
    ┌──────┴──────────┐
    │                 │
┌───┴────────┐  ┌─────┴──────────┐
│   Tarea    │  │                │
├────────────┤  │                │
│ - id       │  │                │
│ - nombre   │  │                │
│ - prioridad│  │                │
│ - completado
└────────────┘
    △
    │
    ├──────────────────────┬─────────────────────┐
    │                      │                     │
┌───┴──────────┐  ┌───────┴────────┐  ┌────────┴─────┐
│ TareaNormal  │  │ TareaUrgente   │  │ GestorTareas │
├──────────────┤  ├────────────────┤  ├──────────────┤
│              │  │ - fechaLimite  │  │ - tareas[]   │
│              │  │                │  │              │
└──────────────┘  └────────────────┘  │ + agregarTarea
                                      │ + listarTareas
                                      │ + marcar...()
                                      │ + eliminar...()
                                      └──────────────┘
```

## 🧪 Pruebas

### Ejecutar tests

```bash
mvn test
```

### Cobertura de tests

- **19 tests** unitarios implementados
- **Cobertura >80%** del código base
- Tests para:
  - Agregar tareas (normales y urgentes)
  - Listar tareas (todas, activas, completadas)
  - Marcar como completada
  - Eliminar tareas
  - Búsqueda por ID
  - Contadores de tareas
  - Polimorfismo

### Resultados esperados

```
[INFO] Tests run: 19, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## 📚 Conceptos aplicados

Este proyecto integra los contenidos de las 7 lecciones del Módulo 4:

| Lección | Tema | Implementación |
|---------|------|-----------------|
| 1 | El lenguaje Java y su entorno | Configuración Maven, estructura base |
| 2 | Algoritmos | Lógica CRUD en `GestorTareas` |
| 3 | Entorno Java para programación | Tipos, operadores, estructuras de control |
| 4 | Aplicaciones de consola | Menú interactivo con `Scanner` |
| 5 | Paradigma de POO | Encapsulamiento en `Tarea`, `GestorTareas` |
| 6 | Polimorfismo y diseño | Interfaz `Accionable`, herencia `TareaNormal`/`TareaUrgente` |
| 7 | Pruebas unitarias | Suite de tests `GestorTareasTest` con JUnit5 |

## 🎯 Principios de diseño aplicados

### SOLID

- **S**ingle Responsibility: `GestorTareas` solo gestiona tareas
- **O**pen/Closed: Arquitectura abierta para extensión (nuevos tipos de tareas)
- **L**iskov Substitution: `Tarea` puede reemplazarse por `TareaNormal` o `TareaUrgente`
- **I**nterface Segregation: Interfaz `Accionable` pequeña y cohesiva
- **D**ependency Inversion: Depende de la abstracción `Tarea`, no de implementaciones

### Buenas prácticas

- ✅ Encapsulamiento: atributos privados con getters/setters
- ✅ JavaDoc: documentación completa de todas las clases y métodos
- ✅ Convenciones de nombres: camelCase, nombres descriptivos
- ✅ Validación de entrada: verificación de datos del usuario
- ✅ Manejo de errores: excepciones controladas
- ✅ Código limpio: sin warnings innecesarios

## 📖 Documentación JavaDoc

Generar documentación HTML:

```bash
mvn javadoc:javadoc
```

Los archivos se generarán en `target/site/apidocs/`.

## 🤝 Contribuir

Este es un proyecto educativo. Si deseas mejorar o sugerir cambios:

1. Fork el repositorio
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📝 Roadmap

Posibles mejoras futuras:

- [ ] Persistencia en archivo (JSON/BD)
- [ ] Interfaz gráfica con Swing/JavaFX
- [ ] REST API con Spring Boot
- [ ] Base de datos con JPA/Hibernate
- [ ] Pruebas de integración
- [ ] Logging con SLF4J
- [ ] Docker support

## 📄 Licencia

Este proyecto está bajo la licencia MIT. Ver `LICENSE` para más detalles.

## 👨‍💻 Autor

Proyecto desarrollado como evaluación del Bootcamp Talento Digital by Alkemy.

**Módulo:** Fundamentos de Programación en Java (Módulo 4)
**Institución:** Alkemy
**Año:** 2026

---

## ⚡ Quick Start

```bash
# Clonar y compilar
git clone https://github.com/tu-usuario/SmartTask.git
cd SmartTask
mvn package

# Ejecutar
java -jar target/SmartTask.jar
```

---

**¿Necesitas ayuda?** Revisa la documentación oficial de:
- [Oracle Java Docs](https://docs.oracle.com/en/java/)
- [Maven Guide](https://maven.apache.org/guides/)
- [JUnit5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
