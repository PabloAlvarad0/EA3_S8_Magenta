// Formulario que permite buscar películas por título o identificador.

// Inicio del Codigo

package gui;


import dao.PeliculaDAO;
import modelo.Pelicula;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class BuscarPeliculaForm extends JDialog {

    private JTextField txtId, txtTitulo;
    private JButton btnBuscar, btnCerrar;
    private JTextArea areaResultado;

    public BuscarPeliculaForm(JFrame parent) {
        super(parent, "Buscar Película", true);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("ID Película:"));
        txtId = new JTextField(5);
        panel.add(txtId);

        panel.add(new JLabel("o Título:"));
        txtTitulo = new JTextField(15);
        panel.add(txtTitulo);

        btnBuscar = new JButton("Buscar");
        btnCerrar = new JButton("Cerrar");
        panel.add(btnBuscar);
        panel.add(btnCerrar);

        add(panel, BorderLayout.NORTH);

        areaResultado = new JTextArea(10, 40);
        areaResultado.setEditable(false);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscarPelicula());
        btnCerrar.addActionListener(e -> dispose());

        pack();
        setLocationRelativeTo(parent);
    }

    private void buscarPelicula() {
        PeliculaDAO dao = new PeliculaDAO();
        areaResultado.setText("");
        try {
            if (!txtId.getText().trim().isEmpty()) {
                int id = Integer.parseInt(txtId.getText().trim());
                Pelicula pelicula = dao.buscarPeliculaPorId(id);
                if (pelicula != null) {
                    areaResultado.setText(pelicula.toString());
                } else {
                    areaResultado.setText("No se encontró la película con ese ID.");
                }
            } else if (!txtTitulo.getText().trim().isEmpty()) {
                String titulo = txtTitulo.getText().trim();
                List<Pelicula> peliculas = dao.buscarPeliculasPorTitulo(titulo);
                if (peliculas.isEmpty()) {
                    areaResultado.setText("No se encontraron películas con ese título.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Pelicula p : peliculas) {
                        sb.append(p.toString()).append("\n");
                    }
                    areaResultado.setText(sb.toString());
                }
            } else {
                JOptionPane.showMessageDialog(this, "Por favor ingrese ID o Título para buscar", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

// Fin del Codigo