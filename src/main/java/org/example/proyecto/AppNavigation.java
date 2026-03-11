package org.example.proyecto;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class AppNavigation {

    private static StackPane stackPane;

    public  void setStackPane(StackPane stackPane) {
        AppNavigation.stackPane = stackPane;
    }

    public static StackPane getStackPane() {
        return stackPane;
    }

    @FXML
    public  void showPage(Stage stage, String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigation.class.getResource(fxmlPath));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(Objects.requireNonNull(AppNavigation.class.getResource("/Styles/styles.css")).toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (Exception _) {

        }
    }

    public void showView(String fxmlPath, StackPane principalContainter) throws IOException {
        FXMLLoader loader = new FXMLLoader(AppNavigation.class.getResource(fxmlPath));
        Parent root = loader.load();
        setStackPane(principalContainter);
        AppNavigation.getStackPane().getChildren().setAll(root);
    }

    public void showMenuView() {
        if (stackPane == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(AppNavigation.class.getResource("/org/example/proyecto/main-view.fxml"));
            Parent root = loader.load();
            stackPane.getChildren().setAll(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
