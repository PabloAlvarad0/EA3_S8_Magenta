// Experiencia de Aprendizaje 03 - Actividad Formativa 03
// Autor: Pablo Alvarado en Colaboracion con los integrantes del Grupo 04

// Main Frame - Inicio
// Ventana principal que permite acceder a las funciones del sistema de cartelera.


// Inicio del Codigo

package gui;


import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import modelo.Pelicula;
import dao.PeliculaDAO;


public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Gestion Cartelera - Cine Magenta");
        setSize(750, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        
        JButton btnAgregar = new JButton("Agregar Pelicula");
        JButton btnModificar = new JButton("Modificar Pelicula");
        JButton btnEliminar = new JButton("Eliminar Pelicula");
        JButton btnListar = new JButton("Listar Peliculas");
        JButton btnBuscar = new JButton("Buscar Pelicula");
        
        panel.add(btnAgregar);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(btnListar);
        panel.add(btnBuscar);
        
        JTextArea textArea = new JTextArea(15, 50);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        btnListar.addActionListener(e -> {
            PeliculaDAO dao = new PeliculaDAO();
            try {
                List<Pelicula> peliculas = dao.listarPeliculas();
                StringBuilder sb = new StringBuilder();
                for (Pelicula p : peliculas) {
                    sb.append(p.toString()).append("\n");
                }
                textArea.setText(sb.toString());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error al listar peliculas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnAgregar.addActionListener(e -> {
            PeliculaForm formulario = new PeliculaForm(this);
            formulario.setVisible(true);
        });
        
        btnModificar.addActionListener(e -> {
            ModificarPeliculaForm dialog = new ModificarPeliculaForm(this);
            dialog.setVisible(true);
        });
        
        btnEliminar.addActionListener(e -> {
            EliminarPeliculaForm dialog = new EliminarPeliculaForm(this);
            dialog.setVisible(true);
        });
        
        btnBuscar.addActionListener(e -> {
            BuscarPeliculaForm dialog = new BuscarPeliculaForm(this);
            dialog.setVisible(true);
        });
        
    }
    
    
}

// Fin del Codigo