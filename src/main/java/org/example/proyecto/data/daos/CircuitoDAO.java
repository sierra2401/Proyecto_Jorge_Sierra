package org.example.proyecto.data.daos;

import org.example.proyecto.data.Conexion;
import org.example.proyecto.data.entity.Circuito;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CircuitoDAO {

    private Connection conn;

    public CircuitoDAO() {

    }

    public CircuitoDAO(Connection conn) {
        this.conn = conn;
    }

    // Crear un nuevo circuito
    public boolean crearCircuito(Circuito circuito) {
        String query = "INSERT INTO circuitos (name_circuito, country_circuito, lenght_circuito, total_turn_circuito, " + "fast_turn_circuito, medium_turn_circuito, low_turn_circuito, description_circuito, " + "full_throttle_distance_circuito, strong_braking_turns_circuito, average_speed_circuito, " + "maximum_speed_circuito, image_path_circuito) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, circuito.getName_circuito());
            ps.setString(2, circuito.getCountry_circuito());
            ps.setDouble(3, circuito.getLenght_circuito());
            ps.setInt(4, circuito.getTotal_turn_circuito());
            ps.setInt(5, circuito.getFast_turn_circuito());
            ps.setInt(6, circuito.getMedium_turn_circuito());
            ps.setInt(7, circuito.getLow_turn_circuito());
            ps.setString(8, circuito.getDescription_circuito());
            ps.setDouble(9, circuito.getFull_throttle_distance_circuito());
            ps.setInt(10, circuito.getStrong_braking_turns_circuito());
            ps.setDouble(11, circuito.getAverage_speed_circuito());
            ps.setDouble(12, circuito.getMaximum_speed_circuito());
            ps.setString(13, circuito.getImage_path_circuito());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Obtener todos los circuitos
    public List<Circuito> obtenerCircuitos() {
        List<Circuito> circuitos = new ArrayList<>();
        String query = "SELECT * FROM circuitos";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Circuito circuito = new Circuito(rs.getInt("id_circuito"), rs.getString("name_circuito"), rs.getString("country_circuito"), rs.getDouble("lenght_circuito"), rs.getInt("total_turn_circuito"), rs.getInt("fast_turn_circuito"), rs.getInt("medium_turn_circuito"), rs.getInt("low_turn_circuito"), rs.getString("description_circuito"), rs.getDouble("full_throttle_distance_circuito"), rs.getInt("strong_braking_turns_circuito"), rs.getDouble("average_speed_circuito"), rs.getDouble("maximum_speed_circuito"), rs.getString("image_path_circuito"));
                circuitos.add(circuito);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return circuitos;
    }

    // Actualizar un circuito existente
    public boolean actualizarCircuito(Circuito circuito) {
        String query = "UPDATE circuitos SET name_circuito = ?, country_circuito = ?, lenght_circuito = ?, " + "total_turn_circuito = ?, fast_turn_circuito = ?, medium_turn_circuito = ?, low_turn_circuito = ?, " + "description_circuito = ?, full_throttle_distance_circuito = ?, strong_braking_turns_circuito = ?, " + "average_speed_circuito = ?, maximum_speed_circuito = ?, image_path_circuito = ? " + "WHERE id_circuito = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, circuito.getName_circuito());
            ps.setString(2, circuito.getCountry_circuito());
            ps.setDouble(3, circuito.getLenght_circuito());
            ps.setInt(4, circuito.getTotal_turn_circuito());
            ps.setInt(5, circuito.getFast_turn_circuito());
            ps.setInt(6, circuito.getMedium_turn_circuito());
            ps.setInt(7, circuito.getLow_turn_circuito());
            ps.setString(8, circuito.getDescription_circuito());
            ps.setDouble(9, circuito.getFull_throttle_distance_circuito());
            ps.setInt(10, circuito.getStrong_braking_turns_circuito());
            ps.setDouble(11, circuito.getAverage_speed_circuito());
            ps.setDouble(12, circuito.getMaximum_speed_circuito());
            ps.setString(13, circuito.getImage_path_circuito());
            ps.setInt(14, circuito.getId_circuito());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Eliminar un circuito por ID
    public boolean eliminarCircuito(int id) {
        String query = "DELETE FROM circuitos WHERE id_circuito = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Obtener un circuito por su ID
    public Circuito obtenerCircuitoPorId(int id) {
        String query = "SELECT * FROM circuitos WHERE id_circuito = ?";
        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Circuito(rs.getInt("id_circuito"), rs.getString("name_circuito"), rs.getString("country_circuito"), rs.getDouble("lenght_circuito"), rs.getInt("total_turn_circuito"), rs.getInt("fast_turn_circuito"), rs.getInt("medium_turn_circuito"), rs.getInt("low_turn_circuito"), rs.getString("description_circuito"), rs.getDouble("full_throttle_distance_circuito"), rs.getInt("strong_braking_turns_circuito"), rs.getDouble("average_speed_circuito"), rs.getDouble("maximum_speed_circuito"), rs.getString("image_path_circuito"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Si no se encuentra ningún circuito con ese ID
    }
}

