import java.awt.*;
import java.sql.*;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CrudEquipos extends JFrame {

    private static final String URL =
        "jdbc:mysql://localhost:3306/campeonato?useSSL=false&serverTimezone=UTC";
    private static final String USER = "chewawi";
    private static final String PASS = "130808";

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField tfNombre;
    private JTextField tfLocalidad;

    public CrudEquipos() {
        super("CRUD Equipos - MySQL");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Equipo"));
        tfNombre = new JTextField();
        tfLocalidad = new JTextField();
        form.add(new JLabel("Nombre:"));
        form.add(tfNombre);
        form.add(new JLabel("Localidad:"));
        form.add(tfLocalidad);

        modelo = new DefaultTableModel(
            new String[] { "ID", "Nombre", "Localidad" },
            0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        JScrollPane sp = new JScrollPane(tabla);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRef = new JButton("Refrescar");
        JButton btnAdd = new JButton("Agregar");
        JButton btnUpd = new JButton("Actualizar");
        JButton btnDel = new JButton("Eliminar");
        botones.add(btnRef);
        botones.add(btnAdd);
        botones.add(btnUpd);
        botones.add(btnDel);

        setLayout(new BorderLayout(10, 10));
        add(form, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);

        btnRef.addActionListener(e -> cargarTabla());
        btnAdd.addActionListener(e -> agregar());
        btnUpd.addActionListener(e -> actualizar());
        btnDel.addActionListener(e -> eliminar());

        tabla
            .getSelectionModel()
            .addListSelectionListener(e -> {
                int row = tabla.getSelectedRow();
                if (row >= 0) {
                    tfNombre.setText(String.valueOf(modelo.getValueAt(row, 1)));
                    tfLocalidad.setText(
                        String.valueOf(modelo.getValueAt(row, 2))
                    );
                }
            });

        cargarTabla();
    }

    private Connection abrir() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        String sql =
            "SELECT id_equipo, nombre, localidad FROM equipo ORDER BY id_equipo";
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Vector<Object> fila = new Vector<>();
                fila.add(rs.getInt("id_equipo"));
                fila.add(rs.getString("nombre"));
                fila.add(rs.getString("localidad"));
                modelo.addRow(fila);
            }
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void agregar() {
        String nombre = tfNombre.getText().trim();
        String localidad = tfLocalidad.getText().trim();
        if (nombre.isEmpty() || localidad.isEmpty()) {
            msg("Complete Nombre y Localidad");
            return;
        }
        String sql = "INSERT INTO equipo(nombre, localidad) VALUES (?,?)";
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, nombre);
            ps.setString(2, localidad);
            ps.executeUpdate();
            msg("Equipo agregado");
            cargarTabla();
            limpiarForm();
        } catch (SQLIntegrityConstraintViolationException dup) {
            msg("Nombre duplicado.");
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void actualizar() {
        int row = tabla.getSelectedRow();
        if (row < 0) {
            msg("Seleccione un equipo en la tabla");
            return;
        }
        int id = (Integer) modelo.getValueAt(row, 0);
        String nombre = tfNombre.getText().trim();
        String localidad = tfLocalidad.getText().trim();
        if (nombre.isEmpty() || localidad.isEmpty()) {
            msg("Complete Nombre y Localidad");
            return;
        }
        String sql =
            "UPDATE equipo SET nombre=?, localidad=? WHERE id_equipo=?";
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, nombre);
            ps.setString(2, localidad);
            ps.setInt(3, id);
            ps.executeUpdate();
            msg("Equipo actualizado");
            cargarTabla();
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void eliminar() {
        int row = tabla.getSelectedRow();
        if (row < 0) {
            msg("Seleccione un equipo en la tabla");
            return;
        }
        int id = (Integer) modelo.getValueAt(row, 0);
        if (
            JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar el equipo?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
            ) !=
            JOptionPane.YES_OPTION
        ) return;
        String sql = "DELETE FROM equipo WHERE id_equipo=?";
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();
            msg("Equipo eliminado");
            cargarTabla();
            limpiarForm();
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void limpiarForm() {
        tfNombre.setText("");
        tfLocalidad.setText("");
        tabla.clearSelection();
    }

    private void msg(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

    private void error(Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(
            this,
            ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrudEquipos().setVisible(true));
    }
}
