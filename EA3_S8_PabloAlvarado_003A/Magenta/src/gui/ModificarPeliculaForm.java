// Formulario para editar y actualizar los datos de una película existente.

// Inicio del Codigo

package gui;


import dao.PeliculaDAO;
import modelo.Pelicula;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class ModificarPeliculaForm extends JDialog {

    private JTextField txtId, txtTitulo, txtDirector, txtAnio, txtDuracion;
    private JComboBox<String> comboGenero;
    private JButton btnBuscar, btnGuardar, btnCancelar, btnLimpiar;

    public ModificarPeliculaForm(JFrame parent) {
        super(parent, "Modificar Película", true);
        setLayout(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 10, 10));

        panelCampos.add(new JLabel("ID Película:"));
        txtId = new JTextField();
        panelCampos.add(txtId);

        panelCampos.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        panelCampos.add(txtTitulo);

        panelCampos.add(new JLabel("Director:"));
        txtDirector = new JTextField();
        panelCampos.add(txtDirector);

        panelCampos.add(new JLabel("Anio:"));
        txtAnio = new JTextField();
        panelCampos.add(txtAnio);

        panelCampos.add(new JLabel("Duración (minutos):"));
        txtDuracion = new JTextField();
        panelCampos.add(txtDuracion);

        panelCampos.add(new JLabel("Género:"));
        comboGenero = new JComboBox<>(new String[]{"Comedia", "Drama", "Acción", "Terror", "Ciencia Ficción", "Otro"});
        panelCampos.add(comboGenero);

        add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnBuscar = new JButton("Buscar");
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnBuscar);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnLimpiar);

        add(panelBotones, BorderLayout.SOUTH);

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPelicula();
            }
        });

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarCambios();
            }
        });
        
        btnLimpiar.addActionListener(e -> limpiarCampos());

        btnCancelar.addActionListener(e -> dispose());
        

        pack();
        setLocationRelativeTo(parent);
    }

    private void buscarPelicula() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            PeliculaDAO dao = new PeliculaDAO();
            Pelicula pelicula = dao.buscarPeliculaPorId(id);
            if (pelicula != null) {
                txtTitulo.setText(pelicula.getTitulo());
                txtDirector.setText(pelicula.getDirector());
                txtAnio.setText(String.valueOf(pelicula.getAnio()));
                txtDuracion.setText(String.valueOf(pelicula.getDuracion()));
                comboGenero.setSelectedItem(pelicula.getGenero());
            } else {
                JOptionPane.showMessageDialog(this, "Película no encontrada", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void guardarCambios() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String titulo = txtTitulo.getText().trim();
            String director = txtDirector.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());
            String genero = (String) comboGenero.getSelectedItem();

            if (titulo.isEmpty() || director.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Título y Director son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Pelicula pelicula = new Pelicula(id, titulo, director, anio, duracion, genero);
            PeliculaDAO dao = new PeliculaDAO();
            boolean actualizado = dao.actualizarPelicula(pelicula);

            if (actualizado) {
                JOptionPane.showMessageDialog(this, "Película actualizada", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Anio, Duración y ID deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtDirector.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        comboGenero.setSelectedIndex(0);
        
    }
    
}

// Fin del Codigo