package mx.utez.rescate;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import mx.utez.rescate.controller.MainController;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Carga correcta del FXML desde resources (ruta absoluta)
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/mx/utez/rescate/view/main-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Rescate JavaFX - Préstamos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
