package modelo;

public class ResumenResultados {

    private int total;
    private int aprobados;
    private int suspensos;
    private int reprobados;
    private double sumaPromedios;

    public void registrarResultado(Estudiante estudiante) {

        total++;

        sumaPromedios = sumaPromedios + estudiante.getPromedio();

        if (estudiante.getEstado().equals("Aprobado")) {
            aprobados++;
        } else if (estudiante.getEstado().equals("Suspenso")) {
            suspensos++;
        } else {
            reprobados++;
        }
    }

    public double calcularPorcentaje(int cantidad) {

        if (total == 0) {
            return 0;
        }

        return (double) cantidad / total * 100;
    }

    public double getPromedioGeneral() {

        if (total == 0) {
            return 0;
        }

        return sumaPromedios / total;
    }

    public int getTotal() {
        return total;
    }

    public int getAprobados() {
        return aprobados;
    }

    public int getSuspensos() {
        return suspensos;
    }

    public int getReprobados() {
        return reprobados;
    }
}