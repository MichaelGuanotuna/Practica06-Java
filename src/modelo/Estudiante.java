package modelo;

public class Estudiante {

    private String codigo;
    private String nombre;
    private int[] notas;
    private double promedio;
    private String estado;
    private int solicitudes;

    public Estudiante(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        notas = new int[10];
    }

    public void registrarNota(int posicion, int nota) {
        notas[posicion] = nota;
    }

    public void solicitarNuevoTrabajo() {
        solicitudes++;
    }

    public void calcularPromedio() {

        int suma = 0;

        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }

        promedio = (double) suma / notas.length * 10;

        if (promedio >= 70) {
            estado = "Aprobado";
        } else if (promedio >= 65) {
            estado = "Suspenso";
        } else {
            estado = "Reprobado";
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    public double getPromedio() {
        return promedio;
    }

    public String getEstado() {
        return estado;
    }

    public int getSolicitudes() {
        return solicitudes;
    }
}