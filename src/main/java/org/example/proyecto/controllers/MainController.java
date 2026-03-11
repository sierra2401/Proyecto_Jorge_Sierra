package org.example.proyecto.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.proyecto.AppNavigation;

import java.io.IOException;

public class MainController {

    @FXML
    private StackPane principalContainter;

    private Stage stage;
    private final LoginController loginController = new LoginController();
    private final AppNavigation appNavigation = new AppNavigation();

    @FXML
    void showLoginView(ActionEvent event) {
        loginController.show();
        stage.close();
    }

    @FXML
    void actionVerCircuitos(ActionEvent event) throws IOException {
        appNavigation.showView("/org/example/proyecto/MenuViews/circuits-view.fxml", principalContainter);
    }

    @FXML
    void actionConfiguraciones(ActionEvent event) throws IOException {
        appNavigation.showView("/org/example/proyecto/MenuViews/configurations-view.fxml", principalContainter);
    }
    @FXML
    void actionAmbientes(ActionEvent event) throws IOException {
        appNavigation.showView("/org/example/proyecto/MenuViews/atmospheres-view.fxml", principalContainter);
    }
    @FXML
    void actionPutCircuitos(ActionEvent event) throws IOException {
        appNavigation.setStackPane(principalContainter);
        appNavigation.showView("/org/example/proyecto/MenuViews/circuit-put-view.fxml", principalContainter);
    }

    @FXML
    void actionComentarios(ActionEvent event) throws IOException {
        appNavigation.showView("/org/example/proyecto/MenuViews/comentaries-view.fxml", principalContainter);
    }
}
