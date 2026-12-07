package logistica;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controller {

    // 1. Enlazamos los controles del archivo vista.fxml mediante su fx:id
    @FXML private TextField campoReferencia;
    @FXML private ComboBox<String> selectorEstado;
    @FXML private ListView<String> visorEnvios;
    @FXML private Label etiquetaFeedback;

    // 2. Este método se ejecuta solo de forma automática al abrir la ventana
    @FXML
    public void initialize() {
        // Rellenamos las opciones del desplegable
        selectorEstado.getItems().addAll("En almacén", "En reparto", "Entregado", "Incidencia");

        // Reaccionar a un cambio en un control de la interfaz
        // Detectamos cuando el usuario cambia el valor del ComboBox
        selectorEstado.valueProperty().addListener((observable, valorAnterior, valorNuevo) -> {
            if (valorNuevo != null) {
                etiquetaFeedback.getStyleClass().removeAll("texto-error", "texto-exito");
                etiquetaFeedback.setText("Estado seleccionado: " + valorNuevo + ". Pulse Guardar para confirmar.");
            }
        });
    }

    // 3. Acción conectada a onAction="#accionGuardar"
    @FXML
    public void accionGuardar() {
        String ref = campoReferencia.getText().trim();
        String estado = selectorEstado.getValue();

        // Limpiamos los colores previos del mensaje
        etiquetaFeedback.getStyleClass().removeAll("texto-error", "texto-exito");

        // Validación: comprobar que no estén vacíos
        if (ref.isEmpty() || estado == null) {
            etiquetaFeedback.setText("Error: Debe escribir una referencia y elegir un estado.");
            etiquetaFeedback.getStyleClass().add("texto-error");

            // Alert de error
            Alert alertaError = new Alert(Alert.AlertType.ERROR);
            alertaError.setTitle("Error de validación");
            alertaError.setHeaderText(null);
            alertaError.setContentText("Completa la referencia del envío y selecciona un estado.");
            alertaError.showAndWait();
            return;
        }

        // Guardamos directamente en la lista en memoria (ListView)
        String nuevoRegistro = "ENVÍO [" + ref.toUpperCase() + "] ---> " + estado;
        visorEnvios.getItems().add(nuevoRegistro);

        // Mostramos confirmación en verde en la barra inferior
        etiquetaFeedback.setText("Confirmado: El envío " + ref.toUpperCase() + " se ha registrado.");
        etiquetaFeedback.getStyleClass().add("texto-exito");

        // Alert de confirmación
        Alert alertaOk = new Alert(Alert.AlertType.INFORMATION);
        alertaOk.setTitle("Envío registrado");
        alertaOk.setHeaderText(null);
        alertaOk.setContentText("El envío " + ref.toUpperCase() + " se ha registrado correctamente.");
        alertaOk.showAndWait();

        // Limpiamos los campos de entrada pero mantenemos el mensaje de éxito
        campoReferencia.clear();
        selectorEstado.setValue(null);
        campoReferencia.requestFocus(); // Devuelve el cursor al primer campo para seguir escribiendo
    }

    // 4. Acción conectada a onAction="#accionLimpiar"
    @FXML
    public void accionLimpiar() {
        campoReferencia.clear();
        selectorEstado.setValue(null);
        etiquetaFeedback.getStyleClass().removeAll("texto-error", "texto-exito");
        etiquetaFeedback.setText("Formulario limpiado.");
        campoReferencia.requestFocus();
    }
}