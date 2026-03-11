package org.example.proyecto.data.daos;

import org.example.proyecto.data.Conexion;
import org.example.proyecto.data.entity.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    // Método para crear (insertar) un nuevo usuario
    public boolean crearUsuario(String nombre, String password) {
        String query = "INSERT INTO usuarios (name_Usuarios, password_Usuarios) VALUES (?, ?)";
        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, nombre);
            ps.setString(2, password);

            return ps.executeUpdate() > 0; // Retorna true si se inserta al menos una fila

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Método para leer (obtener) todos los usuarios
    public List<Usuario> obtenerUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String query = "SELECT * FROM usuarios";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("name_Usuarios");
                String password = rs.getString("password_Usuarios");
                Usuario usuario = new Usuario(nombre, password);
                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    // Método para actualizar un usuario existente
    public boolean actualizarUsuario(int id, String nombre, String password) {
        String query = "UPDATE usuarios SET name_Usuarios = ?, password_Usuarios = ? WHERE id = ?";
        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, nombre);
            ps.setString(2, password);
            ps.setInt(3, id);

            return ps.executeUpdate() > 0; // Retorna true si se actualiza al menos una fila

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Método para eliminar un usuario por su ID
    public boolean eliminarUsuario(int id) {
        String query = "DELETE FROM usuarios WHERE id = ?";
        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0; // Retorna true si se elimina al menos una fila

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
