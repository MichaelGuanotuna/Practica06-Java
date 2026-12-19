package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import modelo.Docente;
import modelo.Estudiante;
import modelo.ResumenResultados;

public class VistaReportes extends JFrame {

    private JPanel contentPane;
    private JTabbedPane tabbedPane;

    private JTable tablaDocente1;
    private JTable tablaDocente2;
    private JTable tablaDocente3;
    private JTable tablaDocente4;
    private JTable tablaDocente5;

    private JLabel lblResumen1;
    private JLabel lblResumen2;
    private JLabel lblResumen3;
    private JLabel lblResumen4;
    private JLabel lblResumen5;

    private JLabel lblTotal;
    private JLabel lblPromedio;
    private JLabel lblAprobados;
    private JLabel lblSuspensos;
    private JLabel lblReprobados;

    private JTable[] tablas;
    private JLabel[] resumenes;

    private int contadorDocente = 0;

    public VistaReportes() {

        setTitle("Sistema de Registro de Notas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1000, 500);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        contentPane.add(tabbedPane, BorderLayout.CENTER);

        // Docente 1

        JPanel panelDocente1 = new JPanel();
        panelDocente1.setLayout(new BorderLayout(0, 0));
        tabbedPane.addTab("Docente 1", panelDocente1);

        JScrollPane scrollPane1 = new JScrollPane();
        panelDocente1.add(scrollPane1, BorderLayout.CENTER);

        tablaDocente1 = new JTable();
        tablaDocente1.setModel(crearModelo());
        scrollPane1.setViewportView(tablaDocente1);

        lblResumen1 = new JLabel("Resultados del docente 1");
        panelDocente1.add(lblResumen1, BorderLayout.SOUTH);

        // Docente 2

        JPanel panelDocente2 = new JPanel();
        panelDocente2.setLayout(new BorderLayout(0, 0));
        tabbedPane.addTab("Docente 2", panelDocente2);

        JScrollPane scrollPane2 = new JScrollPane();
        panelDocente2.add(scrollPane2, BorderLayout.CENTER);

        tablaDocente2 = new JTable();
        tablaDocente2.setModel(crearModelo());
        scrollPane2.setViewportView(tablaDocente2);

        lblResumen2 = new JLabel("Resultados del docente 2");
        panelDocente2.add(lblResumen2, BorderLayout.SOUTH);

        // Docente 3

        JPanel panelDocente3 = new JPanel();
        panelDocente3.setLayout(new BorderLayout(0, 0));
        tabbedPane.addTab("Docente 3", panelDocente3);

        JScrollPane scrollPane3 = new JScrollPane();
        panelDocente3.add(scrollPane3, BorderLayout.CENTER);

        tablaDocente3 = new JTable();
        tablaDocente3.setModel(crearModelo());
        scrollPane3.setViewportView(tablaDocente3);

        lblResumen3 = new JLabel("Resultados del docente 3");
        panelDocente3.add(lblResumen3, BorderLayout.SOUTH);

        // Docente 4

        JPanel panelDocente4 = new JPanel();
        panelDocente4.setLayout(new BorderLayout(0, 0));
        tabbedPane.addTab("Docente 4", panelDocente4);

        JScrollPane scrollPane4 = new JScrollPane();
        panelDocente4.add(scrollPane4, BorderLayout.CENTER);

        tablaDocente4 = new JTable();
        tablaDocente4.setModel(crearModelo());
        scrollPane4.setViewportView(tablaDocente4);

        lblResumen4 = new JLabel("Resultados del docente 4");
        panelDocente4.add(lblResumen4, BorderLayout.SOUTH);

        // Docente 5

        JPanel panelDocente5 = new JPanel();
        panelDocente5.setLayout(new BorderLayout(0, 0));
        tabbedPane.addTab("Docente 5", panelDocente5);

        JScrollPane scrollPane5 = new JScrollPane();
        panelDocente5.add(scrollPane5, BorderLayout.CENTER);

        tablaDocente5 = new JTable();
        tablaDocente5.setModel(crearModelo());
        scrollPane5.setViewportView(tablaDocente5);

        lblResumen5 = new JLabel("Resultados del docente 5");
        panelDocente5.add(lblResumen5, BorderLayout.SOUTH);

        // Resultados generales

        JPanel panelGeneral = new JPanel();
        panelGeneral.setLayout(new GridLayout(5, 1, 0, 0));
        tabbedPane.addTab("Resultados generales", panelGeneral);

        lblTotal = new JLabel("Total de estudiantes:");
        panelGeneral.add(lblTotal);

        lblPromedio = new JLabel("Promedio general:");
        panelGeneral.add(lblPromedio);

        lblAprobados = new JLabel("Aprobados:");
        panelGeneral.add(lblAprobados);

        lblSuspensos = new JLabel("Suspensos:");
        panelGeneral.add(lblSuspensos);

        lblReprobados = new JLabel("Reprobados:");
        panelGeneral.add(lblReprobados);

        tablas = new JTable[] {
                tablaDocente1,
                tablaDocente2,
                tablaDocente3,
                tablaDocente4,
                tablaDocente5
        };

        resumenes = new JLabel[] {
                lblResumen1,
                lblResumen2,
                lblResumen3,
                lblResumen4,
                lblResumen5
        };
    }

    private DefaultTableModel crearModelo() {

        String[] columnas = {
                "Código",
                "Estudiante",
                "Promedio",
                "Estado",
                "Solicitudes"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        return modelo;
    }

    public void mostrarDocente(Docente docente,
                               ResumenResultados resumen) {

        DefaultTableModel modelo;

        modelo = (DefaultTableModel) tablas[contadorDocente].getModel();

        modelo.setRowCount(0);

        for (int i = 0; i < docente.getEstudiantes().size(); i++) {

            Estudiante estudiante = docente.getEstudiantes().get(i);

            Object[] fila = {
                    estudiante.getCodigo(),
                    estudiante.getNombre(),
                    redondear(estudiante.getPromedio()),
                    estudiante.getEstado(),
                    estudiante.getSolicitudes()
            };

            modelo.addRow(fila);
        }

        mostrarResumen(resumen);

        contadorDocente++;
    }

    public void mostrarResumen(ResumenResultados resumen) {

        double porcentajeAprobados;
        double porcentajeSuspensos;
        double porcentajeReprobados;

        porcentajeAprobados = resumen.calcularPorcentaje(
                resumen.getAprobados());

        porcentajeSuspensos = resumen.calcularPorcentaje(
                resumen.getSuspensos());

        porcentajeReprobados = resumen.calcularPorcentaje(
                resumen.getReprobados());

        resumenes[contadorDocente].setText(
                "Estudiantes: " + resumen.getTotal()
                + "  |  Promedio: " + redondear(resumen.getPromedioGeneral())
                + "  |  Aprobados: " + redondear(porcentajeAprobados) + "%"
                + "  |  Suspensos: " + redondear(porcentajeSuspensos) + "%"
                + "  |  Reprobados: " + redondear(porcentajeReprobados) + "%"
        );
    }

    public void mostrarResultadosGenerales(ResumenResultados resumen) {

        lblTotal.setText("Total de estudiantes: "
                + resumen.getTotal());

        lblPromedio.setText("Promedio general: "
                + redondear(resumen.getPromedioGeneral()));

        lblAprobados.setText("Aprobados: "
                + resumen.getAprobados() + " - "
                + redondear(resumen.calcularPorcentaje(
                        resumen.getAprobados())) + "%");

        lblSuspensos.setText("Suspensos: "
                + resumen.getSuspensos() + " - "
                + redondear(resumen.calcularPorcentaje(
                        resumen.getSuspensos())) + "%");

        lblReprobados.setText("Reprobados: "
                + resumen.getReprobados() + " - "
                + redondear(resumen.calcularPorcentaje(
                        resumen.getReprobados())) + "%");

        setVisible(true);
    }

    public void mostrarMensaje(String mensaje) {

        JOptionPane.showMessageDialog(this, mensaje);
    }

    private double redondear(double valor) {

        return Math.round(valor * 100) / 100.0;
    }
}