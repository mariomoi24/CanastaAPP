# Canasta Campesina — Aplicación Móvil

Descripción: Aplicación móvil nativa Android desarrollada en **Kotlin** y **Jetpack Compose** para la gestión operativa de "Canasta Campesina". Permite la recolección de datos en campo (offline-first), gestión de "Quedanes" y sincronización con un backend Odoo.

## 🛠 Tecnologías y Stack

El proyecto utiliza un stack moderno de desarrollo Android:

*   **Lenguaje**: [Kotlin](https://kotlinlang.org/) (100%)
*   **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material Design 3)
*   **Inyección de Dependencias**: [Koin](https://insert-koin.io/)
*   **Networking**: [Ktor Client](https://ktor.io/)
*   **Base de Datos Local**: [Room](https://developer.android.com/training/data-storage/room)
*   **Asincronismo**: Coroutines y Flow
*   **Arquitectura**: MVVM con estructura por características (Feature-based)
*   **Navegación**: Compose Navigation
*   **Serialización**: Kotlinx Serialization

## ✨ Funcionalidades Principales

### 1. Autenticación y Seguridad
*   Login contra backend Odoo.
*   Manejo de sesiones mediante **JWT**.
*   Persistencia segura de tokens y datos de usuario.

### 2. Funcionamiento Offline-First
*   La aplicación está diseñada para operar sin conexión a internet.
*   **Sincronización de Catálogos**: Descarga y almacenamiento local de Productores, Productos, Unidades de Medida, Comunidades, etc.
*   **Persistencia Local**: Todos los "Quedanes" creados se guardan primero en la base de datos local (Room).

### 3. Gestión de Quedanes
*   **Creación**: Formulario dinámico para registrar recepciones de producto.
    *   Selección de Productor, Ruta, Comunidad.
    *   Agregar múltiples líneas de productos con validación de precios y cantidades.
*   **Listado**: Visualización del historial de Quedanes locales y sus estados (Pendiente, Sincronizado).
*   **Sincronización**: Envío por lotes de Quedanes pendientes al servidor cuando hay conexión.

### 4. Configuración Dinámica
*   Pantalla de **Configuración** (`Settings`) que permite definir la URL del backend (IP y Puerto) dinámicamente, facilitando el despliegue en diferentes entornos (Dev, Prod, Local) sin recompilar la app.

## 📂 Estructura del Proyecto

El código fuente se organiza por **features** (funcionalidades) para mejor escalabilidad:

```
com.example.canastaapp
├── auth/           # Login y gestión de sesión
├── catalog/        # Lógica de sincronización de catálogos
├── community/      # Gestión de Comunidades
├── core/           # Componentes compartidos, Utilerías, Base de datos global
├── delivery/       # Gestión de Entregas
├── home/           # Pantalla principal
├── producer/       # Gestión de Productores
├── product/        # Gestión de Productos
├── quedan/         # Lógica central de Quedanes (Lista, Creación, Sync)
├── settings/       # Configuración de la app (URL, puerto)
├── unit_of_measure/# Unidades de medida
├── CanastaApp.kt   # Clase de Aplicación + Config de Koin
└── MainActivity.kt # Entry point
```

## 🚀 Configuración y Ejecución

1.  **Requisitos**:
    *   Android Studio Ladybug o superior recomendado.
    *   JDK 11 o 17.
    *   Dispositivo Android con minSdk 24+ (Android 7.0).

2.  **Instalación**:
    ```bash
    git clone https://github.com/mariomoi24/CanastaAPP.git
    cd CanastaApp
    ```

3.  **Configuración de Entorno**:
    *   El proyecto usa `kapt/ksp` para Room. Asegúrate de hacer un "Gradle Sync" al abrirlo.
    *   Para desarrollo local, asegúrate de que tu backend Odoo esté corriendo y sea accesible desde el dispositivo/emulador (recuerda que `localhost` en emulador es `10.0.2.2`).
    *   Puedes configurar la IP del servidor directamente en la pantalla de Login -> Configuración (ícono de engranaje).

## 🔄 Flujo de Trabajo Típico

1.  **Login**: Ingresar credenciales. Si es la primera vez, configurar la URL del servidor.
2.  **Sincronizar Catálogos**: Ir a "Catálogos" y descargar la data maestra.
3.  **Operación en Campo**: Crear Quedanes. Estos se guardan con estado `PENDING`.
4.  **Sincronización**: Al recuperar conexión, ir a la lista de Quedanes y pulsar el botón de envió para subir la información a Odoo.

## 🤝 Contribución

*   Seguir los lineamientos de Material Design 3.
*   Mantener la separación de responsabilidades (ViewModel no debe tener referencias a Context/View).
*   Utilizar Inyección de Dependencias vía Koin para cualquier nueva clase de servicio o repositorio.
