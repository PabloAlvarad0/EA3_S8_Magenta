// Formulario que gestiona la eliminación de películas del sistema.

// Inicio del Codigo

package gui;


import dao.PeliculaDAO;
import modelo.Pelicula;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class EliminarPeliculaForm extends JDialog {

    private JTextField txtId;
    private JButton btnEliminar, btnCancelar, btnLimpiar, btnBuscar;
    private JTextArea areaInfo;

    public EliminarPeliculaForm(JFrame parent) {
        super(parent, "Eliminar Película", true);
        setLayout(new BorderLayout());

        JPanel panelInput = new JPanel(new FlowLayout());
        panelInput.add(new JLabel("ID Película:"));
        txtId = new JTextField(10);
        panelInput.add(txtId);
        
        btnBuscar = new JButton("Buscar");
        panelInput.add(btnBuscar);

        add(panelInput, BorderLayout.NORTH);
        
        areaInfo = new JTextArea(5, 30);
        areaInfo.setEditable(false);
        add(new JScrollPane(areaInfo), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        btnCancelar = new JButton("Cancelar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);
        
        btnBuscar.addActionListener(e -> buscarPelicula());
        btnEliminar.addActionListener(e -> eliminarPelicula());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCancelar.addActionListener(e -> dispose());

        pack();
        setLocationRelativeTo(parent);
    }
    
    private void buscarPelicula() {
        areaInfo.setText("");
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            PeliculaDAO dao = new PeliculaDAO();
            Pelicula pelicula = dao.buscarPeliculaPorId(id);
            if (pelicula != null) {
                areaInfo.setText(pelicula.toString());
            } else {
                JOptionPane.showMessageDialog(this, "Pelicula no encontrada.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarPelicula() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this, "¿Esta seguro que desea eliminar esta pelicula?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                PeliculaDAO dao = new PeliculaDAO();
                boolean eliminado = dao.eliminarPelicula(id);
                if (eliminado) {
                    JOptionPane.showMessageDialog(this, "Pelicula elimninada con exito", "Exito", JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    areaInfo.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo eliminar la pelicula", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "EL ID debe ser un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        areaInfo.setText("");
    }
    
}

// Fin del Codigo