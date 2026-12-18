package controller;

import java.util.ArrayList;

import modelo.Docente;
import modelo.Estudiante;
import modelo.ResumenResultados;
import vista.VistaReportes;

public class ControladorNotas {

    private VistaReportes vista;
    private ArrayList<Docente> docentes;

    public ControladorNotas(VistaReportes vista) {

        this.vista = vista;
        docentes = new ArrayList<Docente>();
    }

    private void cargarDatos() {

        int numero = 1;

        for (int i = 0; i < 5; i++) {

            Docente docente = new Docente("Docente " + (i + 1));

            for (int j = 0; j < 6; j++) {

                String codigo = "E" + numero;
                String nombre = "Estudiante " + numero;

                Estudiante estudiante = new Estudiante(codigo, nombre);

                docente.agregarEstudiante(estudiante);

                numero++;
            }

            docentes.add(docente);
        }
    }

    public void ejecutar() {

        cargarDatos();

        HiloDocente[] hilos = new HiloDocente[docentes.size()];

        for (int i = 0; i < hilos.length; i++) {

            hilos[i] = new HiloDocente(docentes.get(i));

            hilos[i].start();
        }

        try {

            for (int i = 0; i < hilos.length; i++) {

                hilos[i].join();
            }

        } catch (InterruptedException e) {

            vista.mostrarMensaje("Error en la ejecucion de los hilos");

            return;
        }

        mostrarResultados();
    }

    private void mostrarResultados() {

        ResumenResultados resumenGeneral = new ResumenResultados();

        for (int i = 0; i < docentes.size(); i++) {

            Docente docente = docentes.get(i);

            ResumenResultados resumenDocente = new ResumenResultados();

            for (int j = 0; j < docente.getEstudiantes().size(); j++) {

                Estudiante estudiante = docente.getEstudiantes().get(j);

                resumenDocente.registrarResultado(estudiante);

                resumenGeneral.registrarResultado(estudiante);
            }

            vista.mostrarDocente(docente, resumenDocente);
        }

        vista.mostrarResultadosGenerales(resumenGeneral);
    }
}