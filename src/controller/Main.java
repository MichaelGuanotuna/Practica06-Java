package controller;

import vista.VistaReportes;

public class Main {

    public static void main(String[] args) {

        VistaReportes vista = new VistaReportes();

        ControladorNotas controlador = new ControladorNotas(vista);

        controlador.ejecutar();
    }
}