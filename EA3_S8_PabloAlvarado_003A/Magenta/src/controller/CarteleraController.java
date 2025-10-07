// Controlador que coordina las operaciones entre la interfaz y el acceso a datos.

// Inicio del Codigo

package controller;

import dao.PeliculaDAO;
import dao.DataAccessException;
import modelo.Pelicula;

import java.util.List;

public class CarteleraController {
    private final PeliculaDAO dao;

    public CarteleraController() {
        this.dao = new PeliculaDAO();
    }

    /* Operaciones que la vista puede invocar. 
       - Los errores técnicos se reportan como DataAccessException.
       - Las operaciones retornan boolean o listas según correspondan.
    */

    public boolean crearPelicula(Pelicula p) {
        return dao.crear(p);
    }

    public boolean actualizarPelicula(Pelicula p) {
        return dao.actualizar(p);
    }

    public boolean eliminarPelicula(int id) {
        return dao.eliminar(id);
    }

    public Pelicula buscarPeliculaPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Pelicula> buscarPeliculaPorTitulo(String titulo) {
        return dao.buscarPorTitulo(titulo);
    }

    public List<Pelicula> listarTodas() {
        return dao.listarTodas();
    }
}

// Fin del Codigo