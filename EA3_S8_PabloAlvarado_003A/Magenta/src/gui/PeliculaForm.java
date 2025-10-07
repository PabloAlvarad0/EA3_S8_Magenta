// Formulario que permite registrar nuevas películas en la base de datos.

// Inicio del Codigo

package gui;

import dao.PeliculaDAO;
import modelo.Pelicula;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;


public class PeliculaForm extends JDialog {
    
    private JTextField txtTitulo, txtDirector, txtAnio, txtDuracion;
    private JComboBox<String> comboGenero;
    private JButton btnGuardar, btnCancelar, btnLimpiar;
    
    public PeliculaForm(JFrame parent) {
        super(parent, "Agregar Pelicula", true);
        setLayout(new BorderLayout());
        
        // Panel de campos
        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        
        panelCampos.add(new JLabel("Titulo:"));
        txtTitulo = new JTextField();
        panelCampos.add(txtTitulo);
        
        panelCampos.add(new JLabel("Director:"));
        txtDirector = new JTextField();
        panelCampos.add(txtDirector);
        
        panelCampos.add(new JLabel("Anio:"));
        txtAnio = new JTextField();
        panelCampos.add(txtAnio);
        
        panelCampos.add(new JLabel("Duracion (minutos):"));
        txtDuracion = new JTextField();
        panelCampos.add(txtDuracion);
        
        panelCampos.add(new JLabel("Genero:"));
        comboGenero = new JComboBox<>(new String[]{"Comedia", "Drama", "Acción", "Terror", "Ciencia Ficcion", "Otro"});
        panelCampos.add(comboGenero);
        
        add(panelCampos, BorderLayout.CENTER);
        
        // Panel botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        btnCancelar = new JButton("Cancelar");
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCancelar);
        
        add(panelBotones, BorderLayout.SOUTH);
        
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarPelicula();
            }
        });
        
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCancelar.addActionListener(e -> dispose());
        
        pack();
        setLocationRelativeTo(parent);
        
    }
    
    private void guardarPelicula() {
        try {
            String titulo = txtTitulo.getText().trim();
            String director = txtDirector.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());
            String genero = (String) comboGenero.getSelectedItem();
            
            if (titulo.isEmpty() || director.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Titulo y Director son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Pelicula pelicula = new Pelicula(titulo, director, anio, duracion, genero);
            
            PeliculaDAO dao = new PeliculaDAO();
            boolean exito = dao.insertarPelicula(pelicula);
            
            if (exito) {
                JOptionPane.showMessageDialog(this, "Pelicula guardada exitosamente", "Exito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo guardar la pelicula", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Anio y Duracion deben ser numeros enteros.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtTitulo.setText("");
        txtDirector.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        comboGenero.setSelectedIndex(0);
    }
    
}


// Fin del Codigo