package clienteUDP.clases;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ClienteUDP extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/clienteUDP/vistas/cliente-view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 700, 500);
        stage.setTitle("Cliente UDP - Cuestionario");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
