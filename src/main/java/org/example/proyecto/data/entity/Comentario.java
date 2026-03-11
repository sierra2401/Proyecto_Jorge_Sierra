package org.example.proyecto.data.entity;

public class Comentario {
    private int id_comentario;
    private Circuito circuit_comentario;
    private Configuracion configuration_comentario;
    private Ambiente atmosphere_comentario;
    private String text_comentario;
    private String title_comentario;

    public Comentario (int id_comentario, Circuito circuit_comentario, Configuracion configuration_comentario, Ambiente atmosphere_comentario, String text_comentario, String title_comentario) {
        setId_comentario(id_comentario);
        setCircuit_comentario(circuit_comentario);
        setConfiguration_comentario(configuration_comentario);
        setAtmosphere_comentario(atmosphere_comentario);
        setText_comentario(text_comentario);
        setTitle_comentario(title_comentario);
    }

    public int getId_comentario() {
        return id_comentario;
    }

    public void setId_comentario(int id_comentario) {
        this.id_comentario = id_comentario;
    }

    public Circuito getCircuit_comentario() {
        return circuit_comentario;
    }

    public void setCircuit_comentario(Circuito circuit_comentario) {
        this.circuit_comentario = circuit_comentario;
    }

    public Configuracion getConfiguration_comentario() {
        return configuration_comentario;
    }

    public void setConfiguration_comentario(Configuracion configuration_comentario) {
        this.configuration_comentario = configuration_comentario;
    }

    public Ambiente getAtmosphere_comentario() {
        return atmosphere_comentario;
    }

    public void setAtmosphere_comentario(Ambiente atmosphere_comentario) {
        this.atmosphere_comentario = atmosphere_comentario;
    }

    public String getText_comentario() {
        return text_comentario;
    }

    public void setText_comentario(String text_comentario) {
        this.text_comentario = text_comentario;
    }

    public String getTitle_comentario() {
        return title_comentario;
    }

    public void setTitle_comentario(String title_comentario) {
        this.title_comentario = title_comentario;
    }
}
