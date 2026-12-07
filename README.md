# Registro de Envíos – Prototipo de Escritorio en JavaFX

Aplicación de escritorio desarrollada en **Java** y **JavaFX** para el módulo de Desarrollo de Interfaces (2.º DAM). Su objetivo es gestionar el registro de envíos logísticos en memoria separando completamente el diseño visual (FXML y CSS) de la lógica de negocio, con foco en usabilidad y accesibilidad por teclado.

## Funcionalidades principales
- **Separación Vista / Lógica:** Diseño estructurado con `BorderPane` y `GridPane` en `vista.fxml` y estilos externos en `estilos.css`.
- **Gestión de envíos en memoria:** Alta de registros mostrados en un `ListView` y función de limpieza del formulario.
- **Validación y feedback visual:** Control de campos vacíos con mensajes diferenciados por color (verde para altas correctas, rojo para errores) y reacción en tiempo real al cambiar el estado en el `ComboBox` mediante un `ChangeListener`.
- **Accesibilidad y navegación por teclado:**
  - Resaltado visual del componente activo mediante la pseudoclase CSS `:focused` al navegar con la tecla `Tab`.
  - Edición manual del archivo FXML añadiendo `defaultButton="true"` (confirmar con `Enter`) y `cancelButton="true"` (limpiar con `Esc`).

## Estructura del proyecto
- `src/main/java/logistica/App.java`: Punto de entrada, carga del FXML y hoja de estilos.
- `src/main/java/logistica/Controller.java`: Controlador de eventos, validaciones y listeners.
- `src/main/java/module-info.java`: Configuración modular para JavaFX en JDK moderno.
- `src/main/resources/vista.fxml` y `estilos.css`: Estructura visual y estilos de la interfaz.
- `pom.xml`: Gestión de dependencias con Maven (`javafx-controls`, `javafx-fxml`).

## Tecnologías utilizadas
- Java (Maven)
- JavaFX 21 & Scene Builder
- FXML y CSS

## Cómo ejecutar el proyecto
1. Clona el repositorio y ábrelo como proyecto Maven en **IntelliJ IDEA**.
2. Sincroniza las dependencias desde el panel de Maven (`Reload All Maven Projects`).
3. Ejecuta la clase `App.java`.

---
*Desarrollado por Derek Silvestre – Estudiante de 2.º DAM.*
