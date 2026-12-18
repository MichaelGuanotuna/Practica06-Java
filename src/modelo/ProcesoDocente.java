package modelo;

import java.util.ArrayList;
import java.util.Random;

public class ProcesoDocente implements Runnable {

    private Docente docente;
    private Random aleatorio;

    public ProcesoDocente(Docente docente) {

        this.docente = docente;
        aleatorio = new Random();
    }

    @Override
    public void run() {

        ArrayList<Estudiante> estudiantes = docente.getEstudiantes();

        for (int i = 0; i < estudiantes.size(); i++) {

            Estudiante estudiante = estudiantes.get(i);

            for (int j = 0; j < estudiante.getNotas().length; j++) {

                int nota = aleatorio.nextInt(11);

                while (nota <= 2) {

                    estudiante.solicitarNuevoTrabajo();

                    nota = aleatorio.nextInt(11);
                }

                estudiante.registrarNota(j, nota);
            }

            estudiante.calcularPromedio();
        }
    }
}