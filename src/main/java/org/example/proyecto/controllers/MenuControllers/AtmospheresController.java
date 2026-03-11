package org.example.proyecto.controllers.MenuControllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import org.example.proyecto.data.daos.AmbienteDAO;
import org.example.proyecto.data.entity.Ambiente;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class AtmospheresController implements Initializable {
    private final AmbienteDAO ambienteDAO = new AmbienteDAO();

    @FXML
    private ListView<String> atmospheresListView = new ListView<>();

    @FXML
    private Label atmospheresTitle = new Label();

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        List<Ambiente> ambientes = ambienteDAO.obtenerAmbientes();

        List<String> nombres = new ArrayList<>();
        for (int i = 0; i < ambientes.size(); i++) {
            nombres.add((i + 1) + ". " + ambientes.get(i).getName_ambientes());
        }
        atmospheresListView.getItems().addAll(nombres);
    }
}