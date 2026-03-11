package org.example.proyecto.data.daos;

import org.example.proyecto.data.Conexion;
import org.example.proyecto.data.entity.Ambiente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AmbienteDAO {

    // Crear un nuevo ambiente
    public boolean crearAmbiente(Ambiente ambiente) {
        String query = "INSERT INTO ambientes (name_ambientes, ec_ambientes, asphalt_condition_ambientes, rain_ambientes, temperature_ambientes, wind_intensity_ambientes) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, ambiente.getName_ambientes());
            ps.setDouble(2, ambiente.getEc_ambientes());
            ps.setInt(3, ambiente.getAsphalt_condition_ambientes());
            ps.setBoolean(4, ambiente.isRain_ambientes());
            ps.setDouble(5, ambiente.getTemperature_ambientes());
            ps.setDouble(6, ambiente.getWind_intensity_ambientes());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Obtener todos los ambientes
    public List<Ambiente> obtenerAmbientes() {
        List<Ambiente> ambientes = new ArrayList<>();
        String query = "SELECT * FROM ambientes";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ambiente ambiente = new Ambiente(rs.getInt("id_ambientes"), rs.getString("name_ambientes"), rs.getDouble("ec_ambientes"), rs.getInt("asphalt_condition_ambientes"), rs.getBoolean("rain_ambientes"), rs.getDouble("temperature_ambientes"), rs.getDouble("wind_intensity_ambientes"));
                ambientes.add(ambiente);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ambientes;
    }

    // Obtener un ambiente por ID
    public Ambiente obtenerAmbientePorId(int id) {
        String query = "SELECT * FROM ambientes WHERE id_ambientes = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Ambiente(rs.getInt("id_ambientes"), rs.getString("name_ambientes"), rs.getDouble("ec_ambientes"), rs.getInt("asphalt_condition_ambientes"), rs.getBoolean("rain_ambientes"), rs.getDouble("temperature_ambientes"), rs.getDouble("wind_intensity_ambientes"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Actualizar un ambiente existente
    public boolean actualizarAmbiente(Ambiente ambiente) {
        String query = "UPDATE ambientes SET name_ambientes = ?, ec_ambientes = ?, asphalt_condition_ambientes = ?, rain_ambientes = ?, temperature_ambientes = ?, wind_intensity_ambientes = ? WHERE id_ambientes = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, ambiente.getName_ambientes());
            ps.setDouble(2, ambiente.getEc_ambientes());
            ps.setInt(3, ambiente.getAsphalt_condition_ambientes());
            ps.setBoolean(4, ambiente.isRain_ambientes());
            ps.setDouble(5, ambiente.getTemperature_ambientes());
            ps.setDouble(6, ambiente.getWind_intensity_ambientes());
            ps.setInt(7, ambiente.getId_ambientes());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Eliminar un ambiente por ID
    public boolean eliminarAmbiente(int id) {
        String query = "DELETE FROM ambientes WHERE id_ambientes = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
