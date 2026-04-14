package DAO;

import modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    // Asegúrate de que este archivo esté en la raíz de tu proyecto
    String url = "jdbc:sqlite:entregable.sqlite3";

    public void insertarCliente(Cliente c) {
        try (Connection con = DriverManager.getConnection(url)) {
            // CAMBIO: Usamos "customers" que es el nombre real de la tabla
            String sql = "INSERT INTO customers (name, email, phone, age, money_spent, products_purchased) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getTelefono());
            ps.setInt(4, c.getEdad());
            ps.setDouble(5, c.getDineroGastado());
            ps.setInt(6, c.getProductosComprados());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public Cliente obtenerClientePorId(int id) {
        Cliente c = null;
        try (Connection con = DriverManager.getConnection(url)) {
            // CAMBIO: "customers" en lugar de "entregable"
            String sql = "SELECT * FROM customers WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // OJO: Los nombres de las columnas deben ser los de la base de datos (en inglés)
                c = new Cliente(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("age"),
                        rs.getDouble("money_spent"),
                        rs.getInt("products_purchased")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener: " + e.getMessage());
        }
        return c;
    }

    public List<Cliente> obtenerTodosLosClientes() {
        List<Cliente> lista = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(url)) {
            // CAMBIO: "customers"
            String sql = "SELECT * FROM customers";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("age"),
                        rs.getDouble("money_spent"),
                        rs.getInt("products_purchased")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public double obtenerIngresosTotales() {
        try (Connection con = DriverManager.getConnection(url)) {
            // CAMBIO: "customers" y la columna "money_spent"
            ResultSet rs = con.createStatement().executeQuery("SELECT SUM(money_spent) FROM customers");
            return rs.next() ? rs.getDouble(1) : 0.0;
        } catch (SQLException e) {
            return 0.0;
        }
    }
}