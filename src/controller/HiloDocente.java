package controller;

import modelo.Docente;
import modelo.ProcesoDocente;

public class HiloDocente extends Thread {

    private ProcesoDocente proceso;

    public HiloDocente(Docente docente) {

        proceso = new ProcesoDocente(docente);
    }

    @Override
    public void run() {

        proceso.run();
    }
}