package dao;

import Modelos.Asignatura;
import conexiones.conectorMySQL;

import java.sql.*;

public class AsignaturaDAO {
    private conectorMySQL mysql = new conectorMySQL();

    public void consultarAsignaturas() {
        String sql = "SELECT * FROM asignaturas";
        try (Connection conexion = mysql.conectar();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {
            while (resultado.next()) {
                System.out.println(
                        resultado.getInt("id") + "|" +
                        resultado.getString("codigo") + "|" +
                        resultado.getString("nombre") + "|" +
                        resultado.getInt("creditos") + "|" +
                        resultado.getInt("horas")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertarAsignatura(Asignatura asignatura) {
        String sql = "INSERT INTO asignaturas " +
                "(codigo,nombre,creditos,horas) VALUES (?,?,?,?)";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, asignatura.getCodigo());
            sentencia.setString(2, asignatura.getNombre());
            sentencia.setInt(3, asignatura.getCreditos());
            sentencia.setInt(4, asignatura.getHoras());
            sentencia.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
