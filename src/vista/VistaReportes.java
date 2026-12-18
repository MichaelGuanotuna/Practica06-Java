package vista;

import modelo.Docente;
import modelo.Estudiante;
import modelo.ResumenResultados;

public class VistaReportes {

    public void mostrarDocente(Docente docente, ResumenResultados resumen) {

        System.out.println("\n" + docente.getNombre());

        System.out.println("--------------------------------------------------------------------------");

        System.out.println("Codigo\tEstudiante\t\tPromedio\tEstado\t\tSolicitudes");

        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < docente.getEstudiantes().size(); i++) {

            Estudiante estudiante = docente.getEstudiantes().get(i);

            System.out.println(estudiante.getCodigo() + "\t" +estudiante.getNombre() + "\t\t" +redondear(estudiante.getPromedio()) + "\t\t" + estudiante.getEstado() + "\t\t" +estudiante.getSolicitudes());
        }

        System.out.println("--------------------------------------------------------------------------");

        mostrarResumen(resumen);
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

        System.out.println("Total de estudiantes: " + resumen.getTotal());

        System.out.println("Promedio general: " +
                redondear(resumen.getPromedioGeneral()));

        System.out.println("Aprobados: " + resumen.getAprobados() + " - " + redondear(porcentajeAprobados) + "%");

        System.out.println("Suspensos: " + resumen.getSuspensos() + " - " + redondear(porcentajeSuspensos) + "%");

        System.out.println("Reprobados: " + resumen.getReprobados() + " - " + redondear(porcentajeReprobados) + "%");
    }

    public void mostrarResultadosGenerales(ResumenResultados resumen) {

        System.out.println("\nRESULTADOS GENERALES DEL CURSO");

        System.out.println("--------------------------------------------------------------------------");

        mostrarResumen(resumen);
    }

    public void mostrarMensaje(String mensaje) {

        System.out.println(mensaje);
    }

    private double redondear(double valor) {

        return Math.round(valor * 100) / 100.0;
    }
}