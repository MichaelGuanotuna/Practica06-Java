package modelo;

import java.util.ArrayList;

public class Docente {

    private String nombre;
    private ArrayList<Estudiante> estudiantes;

    public Docente(String nombre) {

        this.nombre = nombre;
        estudiantes = new ArrayList<Estudiante>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }
}