package org.example.proyecto.data.daos;

import org.example.proyecto.data.Conexion;
import org.example.proyecto.data.entity.Configuracion;
import org.example.proyecto.data.entity.Circuito;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConfiguracionDAO {
    // Crear una nueva configuración
    public boolean crearConfiguracion(Configuracion config) {
        String query = "INSERT INTO configuraciones (name_configuraciones, team_configuraciones, circuit_configuraciones, " + "pac_configuraciones, curvature_beam_rear_wing_configuraciones, inclination_rear_wing_configuraciones, " + "separation_diffusor_plates_configuraciones, effective_lenght_bargeboards_configuraciones, " + "inclination_exterior_floor_wing_configuraciones, radius_front_floor_configuraciones, " + "inclination_front_wing_configuraciones, inclination_front_wing_endplate_configuraciones, " + "max_lenght_suspension_configuraciones, min_lenght_suspension_configuraciones, height_configuraciones, " + "tyre_pressure_configuraciones, tyre_duration_configuraciones) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, config.getName_configuraciones());
            ps.setString(2, config.getTeam_configuraciones());
            ps.setInt(3, config.getCircuit_configuraciones().getId_circuito()); // FK
            ps.setDouble(4, config.getPac_configuraciones());
            ps.setDouble(5, config.getCurvature_beam_rear_wing_configuraciones());
            ps.setDouble(6, config.getInclination_rear_wing_configuraciones());
            ps.setDouble(7, config.getSeparation_diffusor_plates_configuraciones());
            ps.setDouble(8, config.getEffective_lenght_bargeboards_configuraciones());
            ps.setDouble(9, config.getInclination_exterior_floor_wing_configuraciones());
            ps.setDouble(10, config.getRadius_front_floor_configuraciones());
            ps.setDouble(11, config.getInclination_front_wing_configuraciones());
            ps.setDouble(12, config.getInclination_front_wing_endplate_configuraciones());
            ps.setDouble(13, config.getMax_lenght_suspension_configuraciones());
            ps.setDouble(14, config.getMin_lenght_suspension_configuraciones());
            ps.setDouble(15, config.getHeight_configuraciones());
            ps.setDouble(16, config.getTyre_pressure_configuraciones());
            ps.setDouble(17, config.getTyre_duration_configuraciones());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Obtener todas las configuraciones
    public List<Configuracion> obtenerConfiguraciones() {
        List<Configuracion> configuraciones = new ArrayList<>();

        String query = """
                     SELECT\s
                         c.id_configuraciones, c.name_configuraciones, c.team_configuraciones,
                         c.circuit_configuraciones, c.pac_configuraciones,
                         c.curvature_beam_rear_wing_configuraciones, c.inclination_rear_wing_configuraciones,
                         c.separation_diffusor_plates_configuraciones, c.effective_lenght_bargeboards_configuraciones,
                         c.inclination_exterior_floor_wing_configuraciones, c.radius_front_floor_configuraciones,
                         c.inclination_front_wing_configuraciones, c.inclination_front_wing_endplate_configuraciones,
                         c.max_lenght_suspension_configuraciones, c.min_lenght_suspension_configuraciones,
                         c.height_configuraciones, c.tyre_pressure_configuraciones, c.tyre_duration_configuraciones,
                \s
                         circ.id_circuito, circ.name_circuito, circ.country_circuito, circ.lenght_circuito,
                         circ.total_turn_circuito, circ.fast_turn_circuito, circ.medium_turn_circuito, circ.low_turn_circuito,
                         circ.description_circuito, circ.full_throttle_distance_circuito, circ.strong_braking_turns_circuito,
                         circ.average_speed_circuito, circ.maximum_speed_circuito, circ.image_path_circuito
                \s
                     FROM configuraciones c
                     JOIN circuitos circ ON c.circuit_configuraciones = circ.id_circuito
                \s""";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Circuito circuito = new Circuito(rs.getInt("id_circuito"), rs.getString("name_circuito"), rs.getString("country_circuito"), rs.getDouble("lenght_circuito"), rs.getInt("total_turn_circuito"), rs.getInt("fast_turn_circuito"), rs.getInt("medium_turn_circuito"), rs.getInt("low_turn_circuito"), rs.getString("description_circuito"), rs.getDouble("full_throttle_distance_circuito"), rs.getInt("strong_braking_turns_circuito"), rs.getDouble("average_speed_circuito"), rs.getDouble("maximum_speed_circuito"), rs.getString("image_path_circuito"));

                Configuracion config = new Configuracion(rs.getInt("id_configuraciones"), rs.getString("name_configuraciones"), rs.getString("team_configuraciones"), circuito, rs.getDouble("pac_configuraciones"), rs.getDouble("curvature_beam_rear_wing_configuraciones"), rs.getDouble("inclination_rear_wing_configuraciones"), rs.getDouble("separation_diffusor_plates_configuraciones"), rs.getDouble("effective_lenght_bargeboards_configuraciones"), rs.getDouble("inclination_exterior_floor_wing_configuraciones"), rs.getDouble("radius_front_floor_configuraciones"), rs.getDouble("inclination_front_wing_configuraciones"), rs.getDouble("inclination_front_wing_endplate_configuraciones"), rs.getDouble("max_lenght_suspension_configuraciones"), rs.getDouble("min_lenght_suspension_configuraciones"), rs.getDouble("height_configuraciones"), rs.getDouble("tyre_pressure_configuraciones"), rs.getDouble("tyre_duration_configuraciones"));

                configuraciones.add(config);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return configuraciones;
    }


    public boolean actualizarConfiguracion(Configuracion config) {
        String query = "UPDATE configuraciones SET name_configuraciones=?, team_configuraciones=?, circuit_configuraciones=?, " + "pac_configuraciones=?, curvature_beam_rear_wing_configuraciones=?, inclination_rear_wing_configuraciones=?, " + "separation_diffusor_plates_configuraciones=?, effective_lenght_bargeboards_configuraciones=?, " + "inclination_exterior_floor_wing_configuraciones=?, radius_front_floor_configuraciones=?, " + "inclination_front_wing_configuraciones=?, inclination_front_wing_endplate_configuraciones=?, " + "max_lenght_suspension_configuraciones=?, min_lenght_suspension_configuraciones=?, height_configuraciones=?, " + "tyre_pressure_configuraciones=?, tyre_duration_configuraciones=? WHERE id_configuraciones=?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, config.getName_configuraciones());
            ps.setString(2, config.getTeam_configuraciones());
            ps.setInt(3, config.getCircuit_configuraciones().getId_circuito());
            ps.setDouble(4, config.getPac_configuraciones());
            ps.setDouble(5, config.getCurvature_beam_rear_wing_configuraciones());
            ps.setDouble(6, config.getInclination_rear_wing_configuraciones());
            ps.setDouble(7, config.getSeparation_diffusor_plates_configuraciones());
            ps.setDouble(8, config.getEffective_lenght_bargeboards_configuraciones());
            ps.setDouble(9, config.getInclination_exterior_floor_wing_configuraciones());
            ps.setDouble(10, config.getRadius_front_floor_configuraciones());
            ps.setDouble(11, config.getInclination_front_wing_configuraciones());
            ps.setDouble(12, config.getInclination_front_wing_endplate_configuraciones());
            ps.setDouble(13, config.getMax_lenght_suspension_configuraciones());
            ps.setDouble(14, config.getMin_lenght_suspension_configuraciones());
            ps.setDouble(15, config.getHeight_configuraciones());
            ps.setDouble(16, config.getTyre_pressure_configuraciones());
            ps.setDouble(17, config.getTyre_duration_configuraciones());
            ps.setInt(18, config.getId_configuraciones());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean eliminarConfiguracion(int id) {
        String query = "DELETE FROM configuraciones WHERE id_configuraciones = ?";
        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Configuracion obtenerConfiguracionPorId(int id) {
        String query = """
                    SELECT 
                        c.id_configuraciones, c.name_configuraciones, c.team_configuraciones,
                        c.circuit_configuraciones, c.pac_configuraciones,
                        c.curvature_beam_rear_wing_configuraciones, c.inclination_rear_wing_configuraciones,
                        c.separation_diffusor_plates_configuraciones, c.effective_lenght_bargeboards_configuraciones,
                        c.inclination_exterior_floor_wing_configuraciones, c.radius_front_floor_configuraciones,
                        c.inclination_front_wing_configuraciones, c.inclination_front_wing_endplate_configuraciones,
                        c.max_lenght_suspension_configuraciones, c.min_lenght_suspension_configuraciones,
                        c.height_configuraciones, c.tyre_pressure_configuraciones, c.tyre_duration_configuraciones,
                
                        circ.id_circuito, circ.name_circuito, circ.country_circuito, circ.lenght_circuito,
                        circ.total_turn_circuito, circ.fast_turn_circuito, circ.medium_turn_circuito, circ.low_turn_circuito,
                        circ.description_circuito, circ.full_throttle_distance_circuito, circ.strong_braking_turns_circuito,
                        circ.average_speed_circuito, circ.maximum_speed_circuito, circ.image_path_circuito
                
                    FROM configuraciones c
                    JOIN circuitos circ ON c.circuit_configuraciones = circ.id_circuito
                    WHERE c.id_configuraciones = ?
                """;

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Circuito circuito = new Circuito(rs.getInt("id_circuito"), rs.getString("name_circuito"), rs.getString("country_circuito"), rs.getDouble("lenght_circuito"), rs.getInt("total_turn_circuito"), rs.getInt("fast_turn_circuito"), rs.getInt("medium_turn_circuito"), rs.getInt("low_turn_circuito"), rs.getString("description_circuito"), rs.getDouble("full_throttle_distance_circuito"), rs.getInt("strong_braking_turns_circuito"), rs.getDouble("average_speed_circuito"), rs.getDouble("maximum_speed_circuito"), rs.getString("image_path_circuito"));

                    return new Configuracion(rs.getInt("id_configuraciones"), rs.getString("name_configuraciones"), rs.getString("team_configuraciones"), circuito, rs.getDouble("pac_configuraciones"), rs.getDouble("curvature_beam_rear_wing_configuraciones"), rs.getDouble("inclination_rear_wing_configuraciones"), rs.getDouble("separation_diffusor_plates_configuraciones"), rs.getDouble("effective_lenght_bargeboards_configuraciones"), rs.getDouble("inclination_exterior_floor_wing_configuraciones"), rs.getDouble("radius_front_floor_configuraciones"), rs.getDouble("inclination_front_wing_configuraciones"), rs.getDouble("inclination_front_wing_endplate_configuraciones"), rs.getDouble("max_lenght_suspension_configuraciones"), rs.getDouble("min_lenght_suspension_configuraciones"), rs.getDouble("height_configuraciones"), rs.getDouble("tyre_pressure_configuraciones"), rs.getDouble("tyre_duration_configuraciones"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


}
