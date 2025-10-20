package ClasesCodeChadsAcademy;

public class ClaseAcademy {
    private Alumno[] alumnos;

    public ClaseAcademy(Alumno[] alumnos) {
        this.alumnos = alumnos;
    }

    public Alumno getMejorPromedio() {
        Alumno mejor = alumnos[0];
        for (Alumno a : alumnos) {
            if (a.getPromedio() > mejor.getPromedio()) {
                mejor = a;
            }
        }
        return mejor;
    }

    public Alumno getMasRegular() {
        Alumno regular = alumnos[0];
        for (Alumno a : alumnos) {
            if (a.getDesviacion() < regular.getDesviacion()) {
                regular = a;
            }
        }
        return regular;
    }

    public Alumno getPeorEnPrueba(int numeroPrueba) {
        Alumno peor = alumnos[0];
        for (Alumno a : alumnos) {
            if (a.getNota(numeroPrueba) < peor.getNota(numeroPrueba)) {
                peor = a;
            }
        }
        return peor;
    }

    public void mostrarRanking() {
        Alumno mejor = getMejorPromedio();
        Alumno regular = getMasRegular();
        Alumno peor3 = getPeorEnPrueba(2); // tercera prueba (índice 2)

        System.out.println("\nRanking Final");
        System.out.println("Mejor promedio: " + mejor.getPromedio());
        System.out.println("Más regular: promedio = " + regular.getPromedio());
        System.out.println("Peor en la tercera prueba: nota = " + peor3.getNota(2));
    }
}

