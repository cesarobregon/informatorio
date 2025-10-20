package ClasesCodeChadsAcademy;

public class CodeChadsAcademy {
    public static void main(String[] args) {
        // Crear notas del alumno principal (manual)
        int[] notas = {75, 55, 90, 100, 95};
        Alumno alumno = new Alumno(notas);

        // Evaluaciones individuales
        if (alumno.aproboTodas()) {
            System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
        } else if (alumno.reproboTodas()) {
            System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
        } else {
            System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
        }

        System.out.println("Mayor salto entre pruebas: " + alumno.getMayorSalto());
        if (alumno.esProgresivo()) {
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
        }

        alumno.mostrarNotasOrdenadas();

        double total = alumno.getPromedio() * 5;
        if (total < 250) {
            System.out.println("Normie total ");
        } else if (total < 350) {
            System.out.println("Soft Chad");
        } else if (total < 450) {
            System.out.println("Chad");
        } else {
            System.out.println("Stone Chad definitivo");
        }

        // Clase con varios alumnos
        Alumno[] alumnos = {
            new Alumno(new int[]{75, 55, 90, 100, 95}),
            new Alumno(new int[]{60, 65, 70, 65, 70}),
            new Alumno(new int[]{100, 90, 80, 90, 95}),
            new Alumno(new int[]{40, 55, 50, 100, 70})
        };

        ClaseAcademy clase = new ClaseAcademy(alumnos);
        clase.mostrarRanking();
    }
}

