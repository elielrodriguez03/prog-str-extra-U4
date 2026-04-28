module mx.utez.rescate {
    requires javafx.controls;
    requires javafx.fxml;

    opens mx.utez.rescate.controller to javafx.fxml;
    exports mx.utez.rescate;
}
