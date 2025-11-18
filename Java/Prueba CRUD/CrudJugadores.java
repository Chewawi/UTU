import java.awt.*;
import java.sql.*;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CrudJugadores extends JFrame {

    private JTextField tfNombre;
    private JComboBox<String> cbEquipo;
    private JTable tabla;
    private DefaultTableModel modelo;

    private static final String URL = "jdbc:mysql://localhost:3306/campeonato";
    private static final String USER = "chewawi";
    private static final String PASS = "130808";

    public CrudJugadores() {
        super("CRUD Jugadores - MySQL");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Jugador"));
        tfNombre = new JTextField();
        cbEquipo = new JComboBox<>();
        form.add(new JLabel("Nombre:"));
        form.add(tfNombre);
        form.add(new JLabel("Equipo:"));
        form.add(cbEquipo);

        modelo = new DefaultTableModel(
            new String[] { "ID", "Jugador", "Equipo" },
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
                    cbEquipo.setSelectedItem(
                        String.valueOf(modelo.getValueAt(row, 2))
                    );
                }
            });

        cargarEquipos();
        cargarTabla();
    }

    private Connection abrir() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private void cargarEquipos() {
        cbEquipo.removeAllItems();
        try (
            Connection c = abrir();
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT nombre FROM equipo ORDER BY nombre"
            )
        ) {
            while (rs.next()) cbEquipo.addItem(rs.getString("nombre"));
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        String sql = """
                SELECT j.id_jugador, j.nombre AS jugador, e.nombre AS equipo
                FROM jugador j
                JOIN equipo e ON j.id_equipo = e.id_equipo
                ORDER BY j.id_jugador
            """;
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Vector<Object> fila = new Vector<>();
                fila.add(rs.getInt("id_jugador"));
                fila.add(rs.getString("jugador"));
                fila.add(rs.getString("equipo"));
                modelo.addRow(fila);
            }
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void agregar() {
        String nombre = tfNombre.getText().trim();
        String equipo = (String) cbEquipo.getSelectedItem();
        if (nombre.isEmpty() || equipo == null) {
            msg("Complete todos los campos");
            return;
        }
        String sql =
            "INSERT INTO jugador(nombre, id_equipo) VALUES (?, (SELECT id_equipo FROM equipo WHERE nombre=?))";
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, nombre);
            ps.setString(2, equipo);
            ps.executeUpdate();
            msg("Jugador agregado");
            cargarTabla();
            tfNombre.setText("");
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void actualizar() {
        int row = tabla.getSelectedRow();
        if (row < 0) {
            msg("Seleccione un jugador");
            return;
        }
        int id = (Integer) modelo.getValueAt(row, 0);
        String nombre = tfNombre.getText().trim();
        String equipo = (String) cbEquipo.getSelectedItem();
        String sql = """
                UPDATE jugador
                SET nombre=?, id_equipo=(SELECT id_equipo FROM equipo WHERE nombre=?)
                WHERE id_jugador=?
            """;
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, nombre);
            ps.setString(2, equipo);
            ps.setInt(3, id);
            ps.executeUpdate();
            msg("Jugador actualizado");
            cargarTabla();
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void eliminar() {
        int row = tabla.getSelectedRow();
        if (row < 0) {
            msg("Seleccione un jugador");
            return;
        }
        int id = (Integer) modelo.getValueAt(row, 0);
        if (
            JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar este jugador?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
            ) !=
            JOptionPane.YES_OPTION
        ) return;
        String sql = "DELETE FROM jugador WHERE id_jugador=?";
        try (
            Connection c = abrir();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();
            msg("Jugador eliminado");
            cargarTabla();
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void msg(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

    private void error(Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrudJugadores().setVisible(true));
    }
}
