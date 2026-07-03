package mx.edu.utez.persona.model.dao;

import mx.edu.utez.persona.model.Alumno;
import mx.edu.utez.persona.utils.SQLConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDao implements dao<Alumno, String> {

    @Override
    public boolean create(Alumno entidad) {
        String sql = "INSERT INTO ALUMNO (MATRICULA, NOMBRE, APELLIDOS, EDAD, CORREOELECTRONICO, SEXO) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, entidad.getMatricula());
            ps.setString(2, entidad.getNombre());
            ps.setString(3, entidad.getApellidos());
            ps.setInt(4, entidad.getEdad());
            ps.setString(5, entidad.getCorreoElectronico());
            ps.setString(6, entidad.getSexo());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Alumno> getAll() {
        List<Alumno> datos = new ArrayList<>();
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM ALUMNO");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Alumno a = new Alumno();
                a.setMatricula(rs.getString("MATRICULA"));
                a.setNombre(rs.getString("NOMBRE"));
                a.setApellidos(rs.getString("APELLIDOS"));
                a.setEdad(rs.getInt("EDAD"));
                a.setCorreoElectronico(rs.getString("CORREOELECTRONICO"));
                a.setSexo(rs.getString("SEXO"));
                datos.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return datos;
    }

    @Override
    public Alumno getById(String id) {
        String sql = "SELECT * FROM ALUMNO WHERE MATRICULA = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Alumno a = new Alumno();
                    a.setMatricula(rs.getString("MATRICULA"));
                    a.setNombre(rs.getString("NOMBRE"));
                    a.setApellidos(rs.getString("APELLIDOS"));
                    a.setEdad(rs.getInt("EDAD"));
                    a.setCorreoElectronico(rs.getString("CORREOELECTRONICO"));
                    a.setSexo(rs.getString("SEXO"));
                    return a;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(Alumno entidad) {
        String sql = "UPDATE ALUMNO SET NOMBRE = ?, APELLIDOS = ?, EDAD = ?, CORREOELECTRONICO = ?, SEXO = ? WHERE MATRICULA = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellidos());
            ps.setInt(3, entidad.getEdad());
            ps.setString(4, entidad.getCorreoElectronico());
            ps.setString(5, entidad.getSexo());
            ps.setString(6, entidad.getMatricula());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM ALUMNO WHERE MATRICULA = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
