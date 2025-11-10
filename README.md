# 📱 Proyecto: Consumo de API REST en Android Studio (Guía 14)

**Estudiante:** Paz Molina Alanoca\
**Asignatura:** Programación de Aplicaciones Móviles\
**Institución:** Duoc UC\
**Fecha:** Noviembre 2025

------------------------------------------------------------------------

## 🧩 Descripción General

El presente proyecto corresponde a la **Guía 14: Consumiendo una API
REST**, cuyo objetivo es implementar una aplicación Android desarrollada
en **Kotlin** utilizando **Jetpack Compose** y **MVVM**, que permita
conectarse a un servicio web para obtener información desde una API
externa.

Se desarrolló una estructura modular que incluye capas para la gestión
de datos, repositorio, vista y ViewModel. El sistema muestra una lista
de *posts* obtenidos desde una API pública, aplicando buenas prácticas
de arquitectura y separación de responsabilidades.

------------------------------------------------------------------------

## ⚙️ Tecnologías y Librerías Utilizadas

-   **Lenguaje:** Kotlin\
-   **Arquitectura:** MVVM (Model - ViewModel - View)\
-   **UI:** Jetpack Compose y Material 3\
-   **Networking:** Retrofit 2 + Gson Converter\
-   **Gestión de estado:** `collectAsState()` con `StateFlow`\
-   **Corrutinas:** Kotlin Coroutines para operaciones asíncronas\
-   **Emulador:** Android Emulator API 36 (Android 16.0 "Baklava")

------------------------------------------------------------------------

## 🗂️ Estructura del Proyecto

    com.paz.myapp
    │
    ├── data
    │   ├── model
    │   │   └── Post.kt              # Modelo de datos (id, title, body)
    │   └── remote
    │       ├── ApiService.kt        # Interface con endpoints de la API
    │       └── RetrofitInstance.kt  # Cliente Retrofit configurado
    │
    ├── repository
    │   └── PostRepository.kt        # Fuente de datos (API → ViewModel)
    │
    ├── viewmodel
    │   ├── UiState.kt               # Estados de carga (Loading, Success, Error)
    │   └── PostViewModel.kt         # Lógica y manejo del flujo de datos
    │
    └── ui
        ├── screens
        │   └── PostScreen.kt        # Pantalla principal con lista de posts
        └── theme                    # Configuración visual (colores, tipografía)

------------------------------------------------------------------------

## 🌐 API Utilizada

**Endpoint base:**

``` text
https://jsonplaceholder.typicode.com/
```

**Ejemplo de solicitud:**

``` kotlin
@GET("posts")
suspend fun getPosts(): Response<List<Post>>
```

**Datos recibidos:**\
- `userId`: Int\
- `id`: Int\
- `title`: String\
- `body`: String

------------------------------------------------------------------------

## 🧠 Lógica de Funcionamiento

1.  **MainActivity.kt** carga la pantalla `PostScreen()`.
2.  `PostScreen` invoca el `PostViewModel`, el cual llama a
    `PostRepository`.
3.  El `Repository` solicita los datos al servicio remoto usando
    `Retrofit`.
4.  Cuando la API responde:
    -   Si hay éxito → se muestra la lista de publicaciones.\
    -   Si hay error → se muestra un mensaje en pantalla.\
    -   Si está cargando → se muestra un `CircularProgressIndicator`.

------------------------------------------------------------------------

## 🧩 Resultados Visuales Esperados

La app presenta: - Barra superior con el título "Posts". - Lista con los
títulos y cuerpos de publicaciones obtenidas desde la API. - Indicador
de carga mientras se recuperan los datos. - Mensaje de error si la
conexión falla.

------------------------------------------------------------------------

## 🚀 Ejecución del Proyecto

1.  Clonar el repositorio:

    ``` bash
    git clone https://github.com/Vi8let/AppAPI_Paz.git
    ```

2.  Abrir el proyecto en **Android Studio**.

3.  Sincronizar dependencias (Gradle Sync).

4.  Ejecutar el emulador Android API 36.

5.  Presionar ▶️ **Run App**.

------------------------------------------------------------------------

## 🧾 Conclusión

Con esta actividad se logró: - Comprender el flujo completo de consumo
de datos desde una API REST. - Implementar una arquitectura MVVM
funcional en Kotlin. - Aplicar componentes de Jetpack Compose y Material
Design 3. - Probar la aplicación en un emulador Android con éxito.
