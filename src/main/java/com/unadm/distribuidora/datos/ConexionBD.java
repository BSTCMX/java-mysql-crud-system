package com.unadm.distribuidora.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Conexión JDBC a MySQL para Distribuidora Costa Azul.
 * Credenciales vía variables de entorno (no versionar contraseñas en el código).
 */
public class ConexionBD {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/distribuidora_costa_azul";
    private static final String DEFAULT_USER = "root";

    private static Connection getConnection() throws SQLException {
        String password = System.getenv("MYSQL_PASSWORD");
        if (password == null || password.isEmpty()) {
            throw new SQLException(
                    "MYSQL_PASSWORD is not set. Export it before running (see README). Example: export MYSQL_PASSWORD='your_password'");
        }
        String url = envOrDefault(System.getenv("MYSQL_URL"), DEFAULT_URL);
        String user = envOrDefault(System.getenv("MYSQL_USER"), DEFAULT_USER);
        return DriverManager.getConnection(url, user, password);
    }

    private static String envOrDefault(String value, String defaultValue) {
        return (value != null && !value.isBlank()) ? value : defaultValue;
    }

    public boolean insertarCliente(String codigo, String nombre, String direccion, String telefono) {
        String sql = "INSERT INTO clientes (codigo, nombre_completo, direccion, telefono) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setString(3, direccion);
            ps.setString(4, telefono);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean eliminarCliente(String codigo) {
        String sql = "DELETE FROM clientes WHERE codigo = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean actualizarCliente(String codigo, String nombre, String direccion, String telefono) {
        String sql = "UPDATE clientes SET nombre_completo = ?, direccion = ?, telefono = ? WHERE codigo = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, direccion);
            ps.setString(3, telefono);
            ps.setString(4, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /**
     * Retorna [codigo, nombre_completo, direccion, telefono] o null si no existe.
     */
    public String[] consultarCliente(String codigo) {
        String sql = "SELECT codigo, nombre_completo, direccion, telefono FROM clientes WHERE codigo = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new String[]{
                        rs.getString("codigo"),
                        rs.getString("nombre_completo"),
                        rs.getString("direccion"),
                        rs.getString("telefono")
                    };
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al consultar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public boolean insertarProveedor(String codigo, String razonSocial, String rfc, String telefono, String email) {
        String sql = "INSERT INTO proveedores (codigo, razon_social, rfc, telefono, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.setString(2, razonSocial);
            ps.setString(3, rfc);
            ps.setString(4, telefono);
            ps.setString(5, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar proveedor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean eliminarProveedor(String codigo) {
        String sql = "DELETE FROM proveedores WHERE codigo = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar proveedor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean actualizarProveedor(String codigo, String razonSocial, String rfc, String telefono, String email) {
        String sql = "UPDATE proveedores SET razon_social = ?, rfc = ?, telefono = ?, email = ? WHERE codigo = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, razonSocial);
            ps.setString(2, rfc);
            ps.setString(3, telefono);
            ps.setString(4, email);
            ps.setString(5, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar proveedor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /**
     * Retorna [codigo, razon_social, rfc, telefono, email] o null si no existe.
     */
    public String[] consultarProveedor(String codigo) {
        String sql = "SELECT codigo, razon_social, rfc, telefono, email FROM proveedores WHERE codigo = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new String[]{
                        rs.getString("codigo"),
                        rs.getString("razon_social"),
                        rs.getString("rfc"),
                        rs.getString("telefono"),
                        rs.getString("email")
                    };
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al consultar proveedor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }
}
