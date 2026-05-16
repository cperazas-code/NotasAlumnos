package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAOImpl implements AlumnoDAO {

    @Override
    public void insertar(ui.AlumnoGUI alumno) {
        String sql = "INSERT INTO alumnos (carnet, nombres, apellidos, edad, seccionId) VALUES (?, ?, ?)";
        try (Connection conn = db.DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, alumno.getCarnet());
            ps.setString(2, alumno.getNombres());
            ps.setString(3, alumno.getApellidos());
            ps.setInt(4, alumno.getEdad());
            ps.setInt(5, alumno.getSeccionId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar: " + e.getMessage());
        }
    }

    @Override
    public ui.AlumnoGUI buscarPorCarnet(String carnet) {
        String sql = "SELECT * FROM alumnos WHERE carnet = ?";
        try (Connection conn = db.DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, carnet);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new ui.AlumnoGUI(
                        rs.getString("carnet"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getInt("edad"),
                        rs.getInt("seccionId")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<ui.AlumnoGUI> listarPorSeccion(int seccionId) {
        String sql = "SELECT * FROM alumnos WHERE seccionId = ?";
        List<ui.AlumnoGUI> lista = new ArrayList<>();
        try (Connection conn = db.DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, seccionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new ui.AlumnoGUI(
                        rs.getString("carnet"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getInt("edad"),
                        rs.getInt("seccionId")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public void eliminar(String carnet) {
        String sql = "DELETE FROM alumnos WHERE carnet = ?";
        try (Connection conn = db.DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, carnet);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar: " + e.getMessage());
        }
    }
}