package ui;

import dao.AlumnoDAO;
import dao.AlumnoDAOImpl;
import dao.Alumno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AlumnoGUI extends JFrame {
    private AlumnoDAO alumnoDAO = new AlumnoDAOImpl();

    private JTextField txtCarnet, txtNombres, txtApellidos, txtEdad, txtSeccion;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public AlumnoGUI() {
        setTitle("Sistema de Alumnos");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        // Panel superior - Formulario
        JPanel panelFormulario = new JPanel(new GridLayout(3, 4, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Alumno"));

        txtCarnet = new JTextField();
        txtNombres = new JTextField();
        txtApellidos = new JTextField();
        txtEdad = new JTextField();
        txtSeccion = new JTextField();

        panelFormulario.add(new JLabel("Carnet:"));
        panelFormulario.add(txtCarnet);
        panelFormulario.add(new JLabel("Nombres:"));
        panelFormulario.add(txtNombres);
        panelFormulario.add(new JLabel("Apellidos:"));
        panelFormulario.add(txtApellidos);
        panelFormulario.add(new JLabel("Edad:"));
        panelFormulario.add(txtEdad);
        panelFormulario.add(new JLabel("Seccion ID:"));
        panelFormulario.add(txtSeccion);

        // Panel botones
        JPanel panelBotones = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar por Seccion");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnListar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        // Tabla
        String[] columnas = {"Carnet", "Nombres", "Apellidos", "Edad", "Seccion"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);

        // Layout principal
        setLayout(new BorderLayout());
        add(panelFormulario, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        // Eventos
        btnGuardar.addActionListener(e -> guardarAlumno());
        btnBuscar.addActionListener(e -> buscarAlumno());
        btnListar.addActionListener(e -> listarAlumnos());
        btnEliminar.addActionListener(e -> eliminarAlumno());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    private void guardarAlumno() {
        try {
            Alumno alumno = new Alumno(
                    txtCarnet.getText(),
                    txtNombres.getText(),
                    txtApellidos.getText(),
                    Integer.parseInt(txtEdad.getText()),
                    Integer.parseInt(txtSeccion.getText())
            );
            alumnoDAO.insertar(alumno);
            JOptionPane.showMessageDialog(this, "Alumno guardado correctamente");
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarAlumno() {
        String carnet = JOptionPane.showInputDialog(this, "Ingrese carnet a buscar:");
        if (carnet != null && !carnet.isEmpty()) {
            Alumno alumno = alumnoDAO.buscarPorCarnet(carnet);
            if (alumno != null) {
                modeloTabla.setRowCount(0);
                modeloTabla.addRow(new Object[]{
                        alumno.getCarnet(), alumno.getNombres(), alumno.getApellidos(),
                        alumno.getEdad(), alumno.getSeccionId()
                });
            } else {
                JOptionPane.showMessageDialog(this, "Alumno no encontrado");
            }
        }
    }

    private void listarAlumnos() {
        try {
            int seccion = Integer.parseInt(JOptionPane.showInputDialog(this, "Ingrese ID de seccion:"));
            List<Alumno> lista = alumnoDAO.listarPorSeccion(seccion);
            modeloTabla.setRowCount(0);
            for (Alumno a : lista) {
                modeloTabla.addRow(new Object[]{
                        a.getCarnet(), a.getNombres(), a.getApellidos(),
                        a.getEdad(), a.getSeccionId()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarAlumno() {
        String carnet = JOptionPane.showInputDialog(this, "Ingrese carnet a eliminar:");
        if (carnet != null && !carnet.isEmpty()) {
            alumnoDAO.eliminar(carnet);
            JOptionPane.showMessageDialog(this, "Alumno eliminado");
            limpiarCampos();
            modeloTabla.setRowCount(0);
        }
    }

    private void limpiarCampos() {
        txtCarnet.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtEdad.setText("");
        txtSeccion.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AlumnoGUI().setVisible(true);
        });
    }

    public String getCarnet() {
    }

    public String getNombres() {
    }

    public String getApellidos() {
    }

    public int getEdad() {
    }

    public int getSeccionId() {
    }
}