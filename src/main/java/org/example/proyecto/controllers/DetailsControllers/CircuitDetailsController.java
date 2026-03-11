package org.example.proyecto.controllers.DetailsControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import org.example.proyecto.AppNavigation;
import org.example.proyecto.data.entity.Circuito;
import javafx.scene.image.ImageView;


public class CircuitDetailsController {
    @FXML
    private ImageView imageViewCircuito;

    @FXML
    private Label labelTitleCircuito;

    @FXML
    private Label labelSubtitleCircuito;

    @FXML
    private Label labelDescriptionCircuito;

    @FXML
    private Label labelImageSubtitleCircuitoOne;

    @FXML
    private Label labelImageSubtitleCircuitoTwo;

    @FXML
    private Label labelLowTurnsCircuito;

    @FXML
    private Label labelMediumTurnsCircuito;

    @FXML
    private Label labelFastTurnsCircuito;

    @FXML
    private Label labelBrakingCircuito;

    @FXML
    private Label labelDistanceFullCircuito;

    @FXML
    private Label labelPercentageFullCircuito;

    @FXML
    private Label labelAverageCircuito;

    @FXML
    private Label labelMaximumCircuito;

    private AppNavigation appNavigation = new AppNavigation();

    public void init(Circuito circuito) {
        labelTitleCircuito.setText(circuito.getName_circuito());
        labelSubtitleCircuito.setText(circuito.getCountry_circuito());
        labelDescriptionCircuito.setText(circuito.getDescription_circuito());
        labelImageSubtitleCircuitoOne.setText(String.format("%.3f Km.", circuito.getLenght_circuito()));
        labelImageSubtitleCircuitoTwo.setText(circuito.getTotal_turn_circuito() + " curvas.");
        labelLowTurnsCircuito.setText("Curvas Lentas: " + circuito.getLow_turn_circuito());
        labelMediumTurnsCircuito.setText("Curvas De Media Velocidad: " + circuito.getMedium_turn_circuito());
        labelFastTurnsCircuito.setText("Curvas Rápidas: " + circuito.getFast_turn_circuito());
        labelBrakingCircuito.setText("Frenadas fuertes: " + circuito.getStrong_braking_turns_circuito());
        labelDistanceFullCircuito.setText("Distancia con el pie a fondo: " + String.format("%.3f", circuito.getFull_throttle_distance_circuito()));
        double porcentajeAFondo = calculatePercentage(circuito.getLenght_circuito(), circuito.getFull_throttle_distance_circuito());
        labelPercentageFullCircuito.setText("Porcentaje a fondo de la vuelta: " + String.format("%.2f%%", porcentajeAFondo));
        labelAverageCircuito.setText("Velocidad Media: " + String.format("%.1f", circuito.getAverage_speed_circuito()) + " Km/h");
        labelMaximumCircuito.setText("Velocidad Máxima: " + String.format("%.1f", circuito.getMaximum_speed_circuito()) + " Km/h");

    }

    @FXML
    void goBack (ActionEvent event) {
        appNavigation.showMenuView();
    }

    private double calculatePercentage(double total, double full) {
        return (full / total) * 100;
    }
}
