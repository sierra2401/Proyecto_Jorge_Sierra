package org.example.proyecto.controllers.MenuControllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import org.example.proyecto.data.daos.ComentarioDAO;
import org.example.proyecto.data.entity.Comentario;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ComentariesController implements Initializable {
    private final ComentarioDAO comentarioDAO = new ComentarioDAO();

    @FXML
    private ListView<String> comentariesListView = new ListView<>();

    @FXML
    private Label comentariesTitle = new Label();

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        List<Comentario> comentarios = comentarioDAO.obtenerComentarios();

        List<String> titulos = new ArrayList<>();
        for (int i = 0; i < comentarios.size(); i++) {
            titulos.add((i + 1) + ". " + comentarios.get(i).getTitle_comentario());
        }
        comentariesListView.getItems().addAll(titulos);
    }
}
