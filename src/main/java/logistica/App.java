package logistica;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // 1. Cargamos el diseño desde el archivo FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista.fxml"));
        Parent root = loader.load();

        // 2. Creamos la escena
        Scene scene = new Scene(root);

        // 3. Inyectamos la hoja de estilos CSS
        String rutaCss = getClass().getResource("/estilos.css").toExternalForm();
        scene.getStylesheets().add(rutaCss);

        // 4. Mostramos la ventana
        stage.setTitle("Gestión Logística - Prototipo UX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}