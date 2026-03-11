package org.example.proyecto.data.entity;

public class Ambiente {
    private int id_ambientes;
    private String name_ambientes;
    private double ec_ambientes;
    private int asphalt_condition_ambientes;
    private boolean rain_ambientes;
    private double temperature_ambientes;
    private double wind_intensity_ambientes;

    public Ambiente (int id_ambientes, String name_ambientes, double ec_ambientes, int asphalt_condition_ambientes, boolean rain_ambientes, double temperature_ambientes, double wind_intensity_ambientes) {
        setId_ambientes(id_ambientes);
        setName_ambientes(name_ambientes);
        setEc_ambientes(ec_ambientes);
        setAsphalt_condition_ambientes(asphalt_condition_ambientes);
        setRain_ambientes(rain_ambientes);
        setTemperature_ambientes(temperature_ambientes);
        setWind_intensity_ambientes(wind_intensity_ambientes);
    }

    public int getId_ambientes() {
        return id_ambientes;
    }

    public void setId_ambientes(int id_ambientes) {
        this.id_ambientes = id_ambientes;
    }

    public String getName_ambientes() {
        return name_ambientes;
    }

    public void setName_ambientes(String name_ambientes) {
        this.name_ambientes = name_ambientes;
    }

    public double getEc_ambientes() {
        return ec_ambientes;
    }

    public void setEc_ambientes(double ec_ambientes) {
        this.ec_ambientes = ec_ambientes;
    }

    public int getAsphalt_condition_ambientes() {
        return asphalt_condition_ambientes;
    }

    public void setAsphalt_condition_ambientes(int asphalt_condition_ambientes) {
        this.asphalt_condition_ambientes = asphalt_condition_ambientes;
    }

    public boolean isRain_ambientes() {
        return rain_ambientes;
    }

    public void setRain_ambientes(boolean rain_ambientes) {
        this.rain_ambientes = rain_ambientes;
    }

    public double getTemperature_ambientes() {
        return temperature_ambientes;
    }

    public void setTemperature_ambientes(double temperature_ambientes) {
        this.temperature_ambientes = temperature_ambientes;
    }

    public double getWind_intensity_ambientes() {
        return wind_intensity_ambientes;
    }

    public void setWind_intensity_ambientes(double wind_intensity_ambientes) {
        this.wind_intensity_ambientes = wind_intensity_ambientes;
    }
}
