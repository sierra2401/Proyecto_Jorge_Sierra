package org.example.proyecto.data.entity;

public class Circuito {
    private int id_circuito;
    private String name_circuito;
    private String country_circuito;
    private double lenght_circuito;
    private int total_turn_circuito;
    private int fast_turn_circuito;
    private int medium_turn_circuito;
    private int low_turn_circuito;
    private String description_circuito;
    private double full_throttle_distance_circuito;
    private int strong_braking_turns_circuito;
    private double average_speed_circuito;
    private double maximum_speed_circuito;
    private String image_path_circuito;

    public Circuito(int id_circuito, String name_circuito, String country_circuito, double lenght_circuito, int total_turn_circuito, int fast_turn_circuito, int medium_turn_circuito, int low_turn_circuito, String description_circuito, double full_throttle_distance_circuito, int strong_braking_turns_circuito, double average_speed_circuito, double maximum_speed_circuito, String image_path_circuito) {

        setId_circuito(id_circuito);
        setName_circuito(name_circuito);
        setCountry_circuito(country_circuito);
        setLenght_circuito(lenght_circuito);
        setTotal_turn_circuito(total_turn_circuito);
        setFast_turn_circuito(fast_turn_circuito);
        setMedium_turn_circuito(medium_turn_circuito);
        setLow_turn_circuito(low_turn_circuito);
        setDescription_circuito(description_circuito);
        setFull_throttle_distance_circuito(full_throttle_distance_circuito);
        setStrong_braking_turns_circuito(strong_braking_turns_circuito);
        setAverage_speed_circuito(average_speed_circuito);
        setMaximum_speed_circuito(maximum_speed_circuito);
        setImage_path_circuito(image_path_circuito);
    }


    public int getId_circuito() {
        return id_circuito;
    }

    public void setId_circuito(int id_circuito) {
        this.id_circuito = id_circuito;
    }

    public String getName_circuito() {
        return name_circuito;
    }

    public void setName_circuito(String name_circuito) {
        this.name_circuito = name_circuito;
    }

    public String getCountry_circuito() {
        return country_circuito;
    }

    public void setCountry_circuito(String country_circuito) {
        this.country_circuito = country_circuito;
    }

    public double getLenght_circuito() {
        return lenght_circuito;
    }

    public void setLenght_circuito(double lenght_circuito) {
        this.lenght_circuito = lenght_circuito;
    }

    public int getTotal_turn_circuito() {
        return total_turn_circuito;
    }

    public void setTotal_turn_circuito(int total_turn_circuito) {
        this.total_turn_circuito = total_turn_circuito;
    }

    public int getFast_turn_circuito() {
        return fast_turn_circuito;
    }

    public void setFast_turn_circuito(int fast_turn_circuito) {
        this.fast_turn_circuito = fast_turn_circuito;
    }

    public int getMedium_turn_circuito() {
        return medium_turn_circuito;
    }

    public void setMedium_turn_circuito(int medium_turn_circuito) {
        this.medium_turn_circuito = medium_turn_circuito;
    }

    public int getLow_turn_circuito() {
        return low_turn_circuito;
    }

    public void setLow_turn_circuito(int low_turn_circuito) {
        this.low_turn_circuito = low_turn_circuito;
    }

    public String getDescription_circuito() {
        return description_circuito;
    }

    public void setDescription_circuito(String description_circuito) {
        this.description_circuito = description_circuito;
    }

    public double getFull_throttle_distance_circuito() {
        return full_throttle_distance_circuito;
    }

    public void setFull_throttle_distance_circuito(double full_throttle_distance_circuito) {
        this.full_throttle_distance_circuito = full_throttle_distance_circuito;
    }

    public int getStrong_braking_turns_circuito() {
        return strong_braking_turns_circuito;
    }

    public void setStrong_braking_turns_circuito(int strong_braking_turns_circuito) {
        this.strong_braking_turns_circuito = strong_braking_turns_circuito;
    }

    public double getAverage_speed_circuito() {
        return average_speed_circuito;
    }

    public void setAverage_speed_circuito(double average_speed_circuito) {
        this.average_speed_circuito = average_speed_circuito;
    }

    public double getMaximum_speed_circuito() {
        return maximum_speed_circuito;
    }

    public void setMaximum_speed_circuito(double maximum_speed_circuito) {
        this.maximum_speed_circuito = maximum_speed_circuito;
    }

    public String getImage_path_circuito() {
        return image_path_circuito;
    }

    public void setImage_path_circuito(String image_path_circuito) {
        this.image_path_circuito = image_path_circuito;
    }
}
