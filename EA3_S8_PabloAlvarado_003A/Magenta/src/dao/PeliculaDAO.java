// Gestiona las operaciones CRUD de películas utilizando conexión a la base de datos.

// Inicio del Codigo

package dao;

import modelo.Pelicula;
import db.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO {

    // Crear
    public boolean crear(Pelicula p) {
        String sql = "INSERT INTO peliculas(titulo, director, anio, duracion, genero) VALUES(?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, p.getTitulo());
            stmt.setString(2, p.getDirector());
            stmt.setInt(3, p.getAnio());
            stmt.setInt(4, p.getDuracion());
            stmt.setString(5, p.getGenero());

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        p.setId(rs.getInt(1));
                    }
                }
            }
            return filas > 0;
        } catch (SQLException ex) {
            throw new DataAccessException("Error creando película", ex);
        }
    }

    // Actualizar
    public boolean actualizar(Pelicula p) {
        String sql = "UPDATE peliculas SET titulo=?, director=?, anio=?, duracion=?, genero=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getTitulo());
            stmt.setString(2, p.getDirector());
            stmt.setInt(3, p.getAnio());
            stmt.setInt(4, p.getDuracion());
            stmt.setString(5, p.getGenero());
            stmt.setInt(6, p.getId());

            int filas = stmt.executeUpdate();
            return filas > 0;
        } catch (SQLException ex) {
            throw new DataAccessException("Error actualizando película", ex);
        }
    }

    // Eliminar por id
    public boolean eliminar(int id) {
        String sql = "DELETE FROM peliculas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            return filas > 0;
        } catch (SQLException ex) {
            throw new DataAccessException("Error eliminando película", ex);
        }
    }

    // Buscar por id
    public Pelicula buscarPorId(int id) {
        String sql = "SELECT id, titulo, director, anio, duracion, genero FROM peliculas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPelicula(rs);
                } else {
                    return null;
                }
            }
        } catch (SQLException ex) {
            throw new DataAccessException("Error buscando película por id", ex);
        }
    }

    // Buscar por título (coincidencia parcial)
    public List<Pelicula> buscarPorTitulo(String titulo) {
        String sql = "SELECT id, titulo, director, anio, duracion, genero FROM peliculas WHERE titulo LIKE ?";
        List<Pelicula> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + titulo + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapResultSetToPelicula(rs));
                }
            }
            return lista;
        } catch (SQLException ex) {
            throw new DataAccessException("Error buscando películas por título", ex);
        }
    }

    // Listar todas
    public List<Pelicula> listarTodas() {
        String sql = "SELECT id, titulo, director, anio, duracion, genero FROM peliculas";
        List<Pelicula> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapResultSetToPelicula(rs));
            }
            return lista;
        } catch (SQLException ex) {
            throw new DataAccessException("Error listando películas", ex);
        }
    }

    // Helper: mapear ResultSet -> Pelicula
    private Pelicula mapResultSetToPelicula(ResultSet rs) throws SQLException {
        return new Pelicula(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("director"),
                rs.getInt("anio"),
                rs.getInt("duracion"),
                rs.getString("genero")
        );
    }
}

// Fin del Codigo