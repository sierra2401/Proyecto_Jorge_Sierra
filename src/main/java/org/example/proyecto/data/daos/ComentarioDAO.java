package org.example.proyecto.data.daos;

import org.example.proyecto.data.Conexion;
import org.example.proyecto.data.entity.Ambiente;
import org.example.proyecto.data.entity.Circuito;
import org.example.proyecto.data.entity.Comentario;
import org.example.proyecto.data.entity.Configuracion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComentarioDAO {


    // Crear un nuevo comentario
    public boolean crearComentario(Comentario comentario) {
        String query = "INSERT INTO comentarios (circuit_comentarios, configuration_comentarios, atmosphere_comentarios, text_comentarios, title_comentarios) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, comentario.getCircuit_comentario().getId_circuito());
            ps.setInt(2, comentario.getConfiguration_comentario().getId_configuraciones());
            ps.setInt(3, comentario.getAtmosphere_comentario().getId_ambientes());
            ps.setString(4, comentario.getText_comentario());
            ps.setString(5, comentario.getTitle_comentario());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Obtener todos los comentarios
    public List<Comentario> obtenerComentarios() {
        List<Comentario> comentarios = new ArrayList<>();
        String query = """
                    SELECT 
                        com.id_comentarios, com.text_comentarios, com.title_comentarios,
                
                        circ.id_circuito, circ.name_circuito, circ.country_circuito, circ.lenght_circuito,
                        circ.total_turn_circuito, circ.fast_turn_circuito, circ.medium_turn_circuito, circ.low_turn_circuito,
                        circ.description_circuito, circ.full_throttle_distance_circuito, circ.strong_braking_turns_circuito,
                        circ.average_speed_circuito, circ.maximum_speed_circuito, circ.image_path_circuito,
                
                        conf.id_configuraciones, conf.name_configuraciones, conf.team_configuraciones,
                        conf.pac_configuraciones, conf.curvature_beam_rear_wing_configuraciones,
                        conf.inclination_rear_wing_configuraciones, conf.separation_diffusor_plates_configuraciones,
                        conf.effective_lenght_bargeboards_configuraciones, conf.inclination_exterior_floor_wing_configuraciones,
                        conf.radius_front_floor_configuraciones, conf.inclination_front_wing_configuraciones,
                        conf.inclination_front_wing_endplate_configuraciones, conf.max_lenght_suspension_configuraciones,
                        conf.min_lenght_suspension_configuraciones, conf.height_configuraciones,
                        conf.tyre_pressure_configuraciones, conf.tyre_duration_configuraciones,
                
                        amb.id_ambientes, amb.name_ambientes, amb.ec_ambientes, amb.asphalt_condition_ambientes,
                        amb.rain_ambientes, amb.temperature_ambientes, amb.wind_intensity_ambientes
                
                    FROM comentarios com
                    LEFT JOIN circuitos circ ON com.circuit_comentarios = circ.id_circuito
                    LEFT JOIN configuraciones conf ON com.configuration_comentarios = conf.id_configuraciones
                    LEFT JOIN ambientes amb ON com.atmosphere_comentarios = amb.id_ambientes
                """;

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Circuito circuito = null;
                if (rs.getObject("id_circuito") != null) {
                    circuito = new Circuito(rs.getInt("id_circuito"), rs.getString("name_circuito"), rs.getString("country_circuito"), rs.getDouble("lenght_circuito"), rs.getInt("total_turn_circuito"), rs.getInt("fast_turn_circuito"), rs.getInt("medium_turn_circuito"), rs.getInt("low_turn_circuito"), rs.getString("description_circuito"), rs.getDouble("full_throttle_distance_circuito"), rs.getInt("strong_braking_turns_circuito"), rs.getDouble("average_speed_circuito"), rs.getDouble("maximum_speed_circuito"), rs.getString("image_path_circuito"));
                }

                Configuracion configuracion = null;
                if (rs.getObject("id_configuraciones") != null) {
                    configuracion = new Configuracion(rs.getInt("id_configuraciones"), rs.getString("name_configuraciones"), rs.getString("team_configuraciones"), circuito, rs.getDouble("pac_configuraciones"), rs.getDouble("curvature_beam_rear_wing_configuraciones"), rs.getDouble("inclination_rear_wing_configuraciones"), rs.getDouble("separation_diffusor_plates_configuraciones"), rs.getDouble("effective_lenght_bargeboards_configuraciones"), rs.getDouble("inclination_exterior_floor_wing_configuraciones"), rs.getDouble("radius_front_floor_configuraciones"), rs.getDouble("inclination_front_wing_configuraciones"), rs.getDouble("inclination_front_wing_endplate_configuraciones"), rs.getDouble("max_lenght_suspension_configuraciones"), rs.getDouble("min_lenght_suspension_configuraciones"), rs.getDouble("height_configuraciones"), rs.getDouble("tyre_pressure_configuraciones"), rs.getDouble("tyre_duration_configuraciones"));
                }

                Ambiente ambiente = null;
                if (rs.getObject("id_ambientes") != null) {
                    ambiente = new Ambiente(rs.getInt("id_ambientes"), rs.getString("name_ambientes"), rs.getDouble("ec_ambientes"), rs.getInt("asphalt_condition_ambientes"), rs.getBoolean("rain_ambientes"), rs.getDouble("temperature_ambientes"), rs.getDouble("wind_intensity_ambientes"));
                }

                Comentario comentario = new Comentario(rs.getInt("id_comentarios"), circuito, configuracion, ambiente, rs.getString("text_comentarios"), rs.getString("title_comentarios"));

                comentarios.add(comentario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return comentarios;
    }


    // Obtener un comentario por ID
    public Comentario obtenerComentarioPorId(int id) {
        String query = """
                    SELECT 
                        com.id_comentarios, com.text_comentarios, com.title_comentarios,
                
                        circ.id_circuito, circ.name_circuito, circ.country_circuito, circ.lenght_circuito,
                        circ.total_turn_circuito, circ.fast_turn_circuito, circ.medium_turn_circuito, circ.low_turn_circuito,
                        circ.description_circuito, circ.full_throttle_distance_circuito, circ.strong_braking_turns_circuito,
                        circ.average_speed_circuito, circ.maximum_speed_circuito, circ.image_path_circuito,
                
                        conf.id_configuraciones, conf.name_configuraciones, conf.team_configuraciones,
                        conf.pac_configuraciones, conf.curvature_beam_rear_wing_configuraciones,
                        conf.inclination_rear_wing_configuraciones, conf.separation_diffusor_plates_configuraciones,
                        conf.effective_lenght_bargeboards_configuraciones, conf.inclination_exterior_floor_wing_configuraciones,
                        conf.radius_front_floor_configuraciones, conf.inclination_front_wing_configuraciones,
                        conf.inclination_front_wing_endplate_configuraciones, conf.max_lenght_suspension_configuraciones,
                        conf.min_lenght_suspension_configuraciones, conf.height_configuraciones,
                        conf.tyre_pressure_configuraciones, conf.tyre_duration_configuraciones,
                
                        amb.id_ambientes, amb.name_ambientes, amb.ec_ambientes, amb.asphalt_condition_ambientes,
                        amb.rain_ambientes, amb.temperature_ambientes, amb.wind_intensity_ambientes
                
                    FROM comentarios com
                    JOIN circuitos circ ON com.circuit_comentarios = circ.id_circuito
                    JOIN configuraciones conf ON com.configuration_comentarios = conf.id_configuraciones
                    JOIN ambientes amb ON com.atmosphere_comentarios = amb.id_ambientes
                    WHERE com.id_comentarios = ?
                """;

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Circuito circuito = new Circuito(rs.getInt("id_circuito"), rs.getString("name_circuito"), rs.getString("country_circuito"), rs.getDouble("lenght_circuito"), rs.getInt("total_turn_circuito"), rs.getInt("fast_turn_circuito"), rs.getInt("medium_turn_circuito"), rs.getInt("low_turn_circuito"), rs.getString("description_circuito"), rs.getDouble("full_throttle_distance_circuito"), rs.getInt("strong_braking_turns_circuito"), rs.getDouble("average_speed_circuito"), rs.getDouble("maximum_speed_circuito"), rs.getString("image_path_circuito"));

                    Configuracion configuracion = new Configuracion(rs.getInt("id_configuraciones"), rs.getString("name_configuraciones"), rs.getString("team_configuraciones"), circuito, rs.getDouble("pac_configuraciones"), rs.getDouble("curvature_beam_rear_wing_configuraciones"), rs.getDouble("inclination_rear_wing_configuraciones"), rs.getDouble("separation_diffusor_plates_configuraciones"), rs.getDouble("effective_lenght_bargeboards_configuraciones"), rs.getDouble("inclination_exterior_floor_wing_configuraciones"), rs.getDouble("radius_front_floor_configuraciones"), rs.getDouble("inclination_front_wing_configuraciones"), rs.getDouble("inclination_front_wing_endplate_configuraciones"), rs.getDouble("max_lenght_suspension_configuraciones"), rs.getDouble("min_lenght_suspension_configuraciones"), rs.getDouble("height_configuraciones"), rs.getDouble("tyre_pressure_configuraciones"), rs.getDouble("tyre_duration_configuraciones"));

                    Ambiente ambiente = new Ambiente(rs.getInt("id_ambientes"), rs.getString("name_ambientes"), rs.getDouble("ec_ambientes"), rs.getInt("asphalt_condition_ambientes"), rs.getBoolean("rain_ambientes"), rs.getDouble("temperature_ambientes"), rs.getDouble("wind_intensity_ambientes"));

                    return new Comentario(rs.getInt("id_comentarios"), circuito, configuracion, ambiente, rs.getString("text_comentarios"), rs.getString("title_comentarios"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    // Actualizar un comentario existente
    public boolean actualizarComentario(Comentario comentario) {
        String query = "UPDATE comentarios SET circuit_comentarios = ?, configuration_comentarios = ?, atmosphere_comentarios = ?, text_comentarios = ?, title_comentarios = ? WHERE id_comentarios = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, comentario.getCircuit_comentario().getId_circuito());
            ps.setInt(2, comentario.getConfiguration_comentario().getId_configuraciones());
            ps.setInt(3, comentario.getAtmosphere_comentario().getId_ambientes());
            ps.setString(4, comentario.getText_comentario());
            ps.setString(5, comentario.getTitle_comentario());
            ps.setInt(6, comentario.getId_comentario());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Eliminar un comentario por ID
    public boolean eliminarComentario(int id) {
        String query = "DELETE FROM comentarios WHERE id_comentarios = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
