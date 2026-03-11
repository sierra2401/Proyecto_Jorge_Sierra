package org.example.proyecto.data.entity;

public class Configuracion {
    private int id_configuraciones;
    private String name_configuraciones;
    private String team_configuraciones;
    private Circuito circuit_configuraciones;
    private double pac_configuraciones;
    private double curvature_beam_rear_wing_configuraciones;
    private double inclination_rear_wing_configuraciones;
    private double separation_diffusor_plates_configuraciones;
    private double effective_lenght_bargeboards_configuraciones;
    private double inclination_exterior_floor_wing_configuraciones;
    private double radius_front_floor_configuraciones;
    private double inclination_front_wing_configuraciones;
    private double inclination_front_wing_endplate_configuraciones;
    private double max_lenght_suspension_configuraciones;
    private double min_lenght_suspension_configuraciones;
    private double height_configuraciones;
    private double tyre_pressure_configuraciones;
    private double tyre_duration_configuraciones;

    public Configuracion(int id_configuraciones, String name_configuraciones, String team_configuraciones, Circuito circuit_configuraciones, double pac_configuraciones, double curvature_beam_rear_wing_configuraciones, double inclination_rear_wing_configuraciones, double separation_diffusor_plates_configuraciones, double effective_lenght_bargeboards_configuraciones, double inclination_exterior_floor_wing_configuraciones, double radius_front_floor_configuraciones, double inclination_front_wing_configuraciones, double inclination_front_wing_endplate_configuraciones, double max_lenght_suspension_configuraciones, double min_lenght_suspension_configuraciones, double height_configuraciones, double tyre_pressure_configuraciones, double tyre_duration_configuraciones) {

        setId_configuraciones(id_configuraciones);
        setName_configuraciones(name_configuraciones);
        setTeam_configuraciones(team_configuraciones);
        setCircuit_configuraciones(circuit_configuraciones);
        setPac_configuraciones(pac_configuraciones);
        setCurvature_beam_rear_wing_configuraciones(curvature_beam_rear_wing_configuraciones);
        setInclination_rear_wing_configuraciones(inclination_rear_wing_configuraciones);
        setSeparation_diffusor_plates_configuraciones(separation_diffusor_plates_configuraciones);
        setEffective_lenght_bargeboards_configuraciones(effective_lenght_bargeboards_configuraciones);
        setInclination_exterior_floor_wing_configuraciones(inclination_exterior_floor_wing_configuraciones);
        setRadius_front_floor_configuraciones(radius_front_floor_configuraciones);
        setInclination_front_wing_configuraciones(inclination_front_wing_configuraciones);
        setInclination_front_wing_endplate_configuraciones(inclination_front_wing_endplate_configuraciones);
        setMax_lenght_suspension_configuraciones(max_lenght_suspension_configuraciones);
        setMin_lenght_suspension_configuraciones(min_lenght_suspension_configuraciones);
        setHeight_configuraciones(height_configuraciones);
        setTyre_pressure_configuraciones(tyre_pressure_configuraciones);
        setTyre_duration_configuraciones(tyre_duration_configuraciones);
    }


    public int getId_configuraciones() {
        return id_configuraciones;
    }

    public void setId_configuraciones(int id_configuraciones) {
        this.id_configuraciones = id_configuraciones;
    }

    public String getName_configuraciones() {
        return name_configuraciones;
    }

    public void setName_configuraciones(String name_configuraciones) {
        this.name_configuraciones = name_configuraciones;
    }

    public String getTeam_configuraciones() {
        return team_configuraciones;
    }

    public void setTeam_configuraciones(String team_configuraciones) {
        this.team_configuraciones = team_configuraciones;
    }

    public Circuito getCircuit_configuraciones() {
        return circuit_configuraciones;
    }

    public void setCircuit_configuraciones(Circuito circuit_configuraciones) {
        this.circuit_configuraciones = circuit_configuraciones;
    }

    public double getPac_configuraciones() {
        return pac_configuraciones;
    }

    public void setPac_configuraciones(double pac_configuraciones) {
        this.pac_configuraciones = pac_configuraciones;
    }

    public double getCurvature_beam_rear_wing_configuraciones() {
        return curvature_beam_rear_wing_configuraciones;
    }

    public void setCurvature_beam_rear_wing_configuraciones(double curvature_beam_rear_wing_configuraciones) {
        this.curvature_beam_rear_wing_configuraciones = curvature_beam_rear_wing_configuraciones;
    }

    public double getInclination_rear_wing_configuraciones() {
        return inclination_rear_wing_configuraciones;
    }

    public void setInclination_rear_wing_configuraciones(double inclination_rear_wing_configuraciones) {
        this.inclination_rear_wing_configuraciones = inclination_rear_wing_configuraciones;
    }

    public double getSeparation_diffusor_plates_configuraciones() {
        return separation_diffusor_plates_configuraciones;
    }

    public void setSeparation_diffusor_plates_configuraciones(double separation_diffusor_plates_configuraciones) {
        this.separation_diffusor_plates_configuraciones = separation_diffusor_plates_configuraciones;
    }

    public double getEffective_lenght_bargeboards_configuraciones() {
        return effective_lenght_bargeboards_configuraciones;
    }

    public void setEffective_lenght_bargeboards_configuraciones(double effective_lenght_bargeboards_configuraciones) {
        this.effective_lenght_bargeboards_configuraciones = effective_lenght_bargeboards_configuraciones;
    }

    public double getInclination_exterior_floor_wing_configuraciones() {
        return inclination_exterior_floor_wing_configuraciones;
    }

    public void setInclination_exterior_floor_wing_configuraciones(double inclination_exterior_floor_wing_configuraciones) {
        this.inclination_exterior_floor_wing_configuraciones = inclination_exterior_floor_wing_configuraciones;
    }

    public double getRadius_front_floor_configuraciones() {
        return radius_front_floor_configuraciones;
    }

    public void setRadius_front_floor_configuraciones(double radius_front_floor_configuraciones) {
        this.radius_front_floor_configuraciones = radius_front_floor_configuraciones;
    }

    public double getInclination_front_wing_configuraciones() {
        return inclination_front_wing_configuraciones;
    }

    public void setInclination_front_wing_configuraciones(double inclination_front_wing_configuraciones) {
        this.inclination_front_wing_configuraciones = inclination_front_wing_configuraciones;
    }

    public double getInclination_front_wing_endplate_configuraciones() {
        return inclination_front_wing_endplate_configuraciones;
    }

    public void setInclination_front_wing_endplate_configuraciones(double inclination_front_wing_endplate_configuraciones) {
        this.inclination_front_wing_endplate_configuraciones = inclination_front_wing_endplate_configuraciones;
    }

    public double getMax_lenght_suspension_configuraciones() {
        return max_lenght_suspension_configuraciones;
    }

    public void setMax_lenght_suspension_configuraciones(double max_lenght_suspension_configuraciones) {
        this.max_lenght_suspension_configuraciones = max_lenght_suspension_configuraciones;
    }

    public double getMin_lenght_suspension_configuraciones() {
        return min_lenght_suspension_configuraciones;
    }

    public void setMin_lenght_suspension_configuraciones(double min_lenght_suspension_configuraciones) {
        this.min_lenght_suspension_configuraciones = min_lenght_suspension_configuraciones;
    }

    public double getHeight_configuraciones() {
        return height_configuraciones;
    }

    public void setHeight_configuraciones(double height_configuraciones) {
        this.height_configuraciones = height_configuraciones;
    }

    public double getTyre_pressure_configuraciones() {
        return tyre_pressure_configuraciones;
    }

    public void setTyre_pressure_configuraciones(double tyre_pressure_configuraciones) {
        this.tyre_pressure_configuraciones = tyre_pressure_configuraciones;
    }

    public double getTyre_duration_configuraciones() {
        return tyre_duration_configuraciones;
    }

    public void setTyre_duration_configuraciones(double tyre_duration_configuraciones) {
        this.tyre_duration_configuraciones = tyre_duration_configuraciones;
    }
}
