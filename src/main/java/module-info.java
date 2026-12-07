module com.logistica {
    requires javafx.controls;
    requires javafx.fxml;

    opens logistica to javafx.fxml;
    exports logistica;
}