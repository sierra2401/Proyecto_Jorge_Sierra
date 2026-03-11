package org.example.proyecto.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.proyecto.AppNavigation;

import java.io.IOException;

public class LoginController {

    private Stage stage;
    private AppNavigation appNavigation = new AppNavigation();

    @FXML
    void showSecondPage(ActionEvent event) throws IOException {
        Stage stage = new Stage();
        appNavigation.showPage(stage, "main-view.fxml");
        this.stage.close();
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.show();
    }
}