package org.example.proyecto;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.example.proyecto.controllers.LoginController;
import java.io.IOException;
import java.util.Objects;

public class Application extends javafx.application.Application {


    @Override
    public void start(Stage stage) throws IOException {
        Font.loadFont(Objects.requireNonNull(getClass().getResource("/Fonts/Formula1-Bold.otf")).toExternalForm(), 12);
        Font.loadFont(Objects.requireNonNull(getClass().getResource("/Fonts/Formula1-Regular.otf")).toExternalForm(), 12);
        Font.loadFont(Objects.requireNonNull(getClass().getResource("/Fonts/Formula1-Wide.otf")).toExternalForm(), 12);
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("login-view.fxml"));
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/Styles/styles.css")).toExternalForm());
        stage.setScene(scene);
        LoginController controller = fxmlLoader.getController();
        controller.setStage(stage);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}