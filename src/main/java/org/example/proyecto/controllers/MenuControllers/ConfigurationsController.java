package org.example.proyecto.controllers.MenuControllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import org.example.proyecto.data.daos.ConfiguracionDAO;
import org.example.proyecto.data.entity.Configuracion;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ConfigurationsController implements Initializable {
    private final ConfiguracionDAO configuracionDAO = new ConfiguracionDAO();

    @FXML
    private ListView<String> configurationsListView = new ListView<>();

    @FXML
    private Label configurationTitle = new Label();

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        List<Configuracion> configuraciones = configuracionDAO.obtenerConfiguraciones();

        List<String> nombres = new ArrayList<>();
        for (int i = 0; i < configuraciones.size(); i++) {
            nombres.add((i + 1) + ". " + configuraciones.get(i).getName_configuraciones());
        }
        configurationsListView.getItems().addAll(nombres);
    }


}
