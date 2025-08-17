package co.edu.uniquindio.poo.veterinaria1.app;

import co.edu.uniquindio.poo.veterinaria1.viewcontroller.MainViewController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        var url = Main.class.getResource("/co/edu/uniquindio/poo/veterinaria1/view/MainView.fxml");
        if (url == null) {
            throw new IllegalStateException("No se encontró MainView.fxml en resources.");
        }

        FXMLLoader loader = new FXMLLoader(url);
        Parent root = loader.load();

        // Acceso al controller (por si quieres pasar datos iniciales, etc.)
        MainViewController controller = loader.getController();
        // ejemplo: controller.initData("valor inicial");  // si defines ese método

        Scene scene = new Scene(root);
        stage.setTitle("Veterinaria");
        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(650);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
