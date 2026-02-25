# JhoinerInventory - Gestión de Eventos y Asistentes

Aplicación Android moderna para la gestión de inventario de eventos y sus respectivos asistentes, desarrollada con **Jetpack Compose**, **Room**, **Navigation Compose** y arquitectura **MVVM**. Este proyecto sirve como guía práctica para el manejo de relaciones uno-a-muchos en una base de datos local y una interfaz reactiva.

## Requisitos previos
*   **Android Studio Jellyfish** o superior.
*   **JDK 17** (configurado en las opciones del proyecto).
*   **SDK mínimo**: Android 8.0 (API 26).
*   **SDK objetivo**: Android 14 (API 34).

## Cómo ejecutar el proyecto
1.  Descargar o clonar el código fuente.
2.  Abrir el proyecto en Android Studio.
3.  Esperar a que **Gradle** sincronice las dependencias (necesitarás conexión a internet).
4.  Conectar un dispositivo físico (con la **Depuración USB** e **Instalar vía USB** activados) o iniciar un emulador.
5.  Presionar el botón **Run** (ícono verde) o `Shift + F10`.

## Estructura del proyecto
La organización del código sigue las mejores prácticas de Google:

`app/src/main/java/com/jhoiner/jhoinerinventory/`
|
|-- **MainActivity.kt**                 # Punto de entrada y configuración de Room
|
|-- **data/**
|   |-- **model/**
|   |   |-- `Evento.kt`                 # Entidad Principal (Evento)
|   |   |-- `Asistente.kt`              # Entidad Relacionada (Asistente con FK)
|   |-- **local/**
|   |   |-- `InventoryDao.kt`           # Operaciones de base de datos (CRUD)
|   |   |-- `AppDatabase.kt`            # Configuración de Room Database
|
|-- **ui/**
    |-- **navigation/**
    |   |-- `AppNavigation.kt`          # Rutas y navegación entre pantallas
    |-- **screens/**
    |   |-- `EventoScreen.kt`           # UI de gestión de Eventos (CRUD completo)
    |   |-- `AsistenteScreen.kt`        # UI de gestión de Asistentes (CRUD completo)
    |-- **viewmodel/**
    |   |-- `InventoryViewModel.kt`      # Lógica de negocio y manejo de estado
    |-- **theme/**
        |-- `Color.kt`, `Theme.kt`       # Tema visual de la app (Material 3)

## Arquitectura MVVM
La app implementa el patrón **Model-View-ViewModel** para separar la lógica de datos de la interfaz de usuario:

```text
[ VISTA (Screens) ] <--> [ VIEWMODEL ] <--> [ ROOM DAO ] <--> [ SQLITE ]
```

| Capa | Componente | Responsabilidad |
| :--- | :--- | :--- |
| **Model** | `Evento` / `Asistente` | Define la estructura de datos y la relación entre tablas. |
| **Model** | `InventoryDao` | Define las consultas SQL (Insertar, Editar, Borrar, Listar). |
| **ViewModel** | `InventoryViewModel` | Maneja el estado de la UI y lanza corrutinas. |
| **View** | `*Screen.kt` | Funciones Composables que renderizan la interfaz reactiva. |

## Conceptos clave explicados

### 1. Room Database (Persistencia)
Se utiliza una relación de **uno-a-muchos**. Un `Evento` tiene múltiples `Asistentes`. La entidad `Asistente` utiliza una llave foránea (`ForeignKey`) para vincularse al ID del evento.

### 2. Jetpack Compose (Interfaz de usuario)
Toda la UI se construye con funciones `@Composable`. Se utiliza `collectAsState` para convertir los flujos de datos (`Flow`) de la base de datos en estados que la UI entiende automáticamente.

### 3. Navigation Compose (Navegación)
Se define un grafo de navegación donde se pasan parámetros. Al hacer clic en un evento, se navega a la pantalla de asistentes pasando el ID del evento seleccionado.

### 4. ViewModel y Factory
El `InventoryViewModel` gestiona los datos. Se incluye una `Factory` para inyectar el `InventoryDao` correctamente y asegurar que el estado se mantenga al rotar el dispositivo.

## Funcionalidades de la app
*   **CRUD completo de Eventos**: Crear, listar, editar y eliminar.
*   **CRUD completo de Asistentes**: Gestión de personas vinculadas a un evento.
*   **Borrado en Cascada**: Al eliminar un evento, se eliminan automáticamente todos sus asistentes de la base de datos.
*   **Formularios con Diálogos**: Uso de `AlertDialog` para una edición rápida y fluida.

## Dependencias principales
*   **Room**: Para la base de datos local SQLite.
*   **Navigation Compose**: Para el flujo entre pantallas.
*   **KSP**: Procesador de anotaciones moderno para Kotlin.
*   **Material 3**: Para una interfaz moderna y adaptativa.

---
**Desarrollado para la asignatura de Programación Móvil - Tarea: Relaciones en Room.**
