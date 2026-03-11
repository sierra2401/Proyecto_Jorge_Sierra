package org.example.proyecto.controllers.MenuControllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import org.example.proyecto.AppNavigation;
import org.example.proyecto.controllers.DetailsControllers.CircuitDetailsController;
import org.example.proyecto.data.daos.CircuitoDAO;
import org.example.proyecto.data.entity.Circuito;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CircuitsController implements Initializable {
    private final CircuitoDAO circuitoDAO = new CircuitoDAO();

    @FXML
    private ListView<Circuito> circuitsListView = new ListView<>();

    @FXML
    private Label circuitTitle = new Label();

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        List<Circuito> circuitos = circuitoDAO.obtenerCircuitos();

        // Añadimos los circuitos directamente al ListView (tipo Circuito)
        circuitsListView.getItems().addAll(circuitos);

        // Configuramos el cell factory para mostrar "número. nombre"
        circuitsListView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Circuito item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    int index = getIndex() + 1; // Para que empiece en 1
                    setText(index + ". " + item.getName_circuito());
                }
            }
        });

        // Listener para detectar selección y mostrar detalles
        circuitsListView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                try {
                    showDetallesCircuito(newSelection);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }


    private void showDetallesCircuito(Circuito circuito) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/proyecto/DetailViews/circuit-details-view.fxml"));
        Parent root = loader.load();

        CircuitDetailsController controller = loader.getController();
        controller.init(circuito);

        AppNavigation.getStackPane().getChildren().setAll(root);
    }

}
