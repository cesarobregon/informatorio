public class CodeChadsAcademy {
    public static void main(String[] args) {
        //1ra parte 
        int[] notas = new int[5];
        notas[0] = 75; 
        notas[1] = 55; 
        notas[2] = 90; 

        //nota 4
        if (notas[1] < 60) {
            notas[3] = 100;
        } else {
            notas[3] = notas[1];
        }

        //nota 5
        if ((notas[0] + notas[2]) > 150) {
            notas[4] = 95;
        } else {
            notas[4] = 70;
        }

        // 2da parte
        // 1 verificar si aprobó todas
        int aprobadas = 0;
        for (int n : notas) {
            if (n >= 60) aprobadas++;
        }
        if (aprobadas == notas.length) {
            System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
        } else if (aprobadas == 0) {
            System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
        } else {
            System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
        }

        // 2 prueba más inconsistente
        int mayorSalto = 0;
        int pos = -1;
        for (int i = 0; i < notas.length - 1; i++) {
            int salto = Math.abs(notas[i+1] - notas[i]);
            if (salto > mayorSalto) {
                mayorSalto = salto;
                pos = i;
            }
        }
        System.out.println("Mayor salto fue de " + mayorSalto + " puntos entre la prueba " + (pos+1) + " y la prueba " + (pos+2) + ".");

        // 3 bonus por progreso
        boolean progresivo = true;
        for (int i = 0; i < notas.length - 1; i++) {
            if (notas[i+1] <= notas[i]) {
                progresivo = false;
                break;
            }
        }
        if (progresivo) {
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
        }

        // 4 notas ordenadas
        int[] notasOrdenadas = notas.clone();
        for (int i = 0; i < notasOrdenadas.length - 1; i++) {
            for (int j = i + 1; j < notasOrdenadas.length; j++) {
                if (notasOrdenadas[j] > notasOrdenadas[i]) {
                    int temp = notasOrdenadas[i];
                    notasOrdenadas[i] = notasOrdenadas[j];
                    notasOrdenadas[j] = temp;
                }
            }
        }
        System.out.print("Notas ordenadas de mayor a menor: ");
        for (int n : notasOrdenadas) {
            System.out.print(n + " ");
        }
        System.out.println();

        // 5 evaluación final
        int total = 0;
        for (int n : notas) total += n;

        if (total < 250) {
            System.out.println("Normie total ");
        } else if (total < 350) {
            System.out.println("Soft Chad");
        } else if (total < 450) {
            System.out.println("Chad");
        } else {
            System.out.println("Stone Chad definitivo");
        }

        // 6r anking entre varios alumnos
        int[][] clase = {
            {75, 55, 90, 100, 95},  // alumno 1
            {60, 65, 70, 65, 70},   // alumno 2
            {100, 90, 80, 90, 95},  // alumno 3
            {40, 55, 50, 100, 70}   // alumno 4
        };

        double mejorPromedio = -1;
        int mejorAlumno = -1;
        double menorDesviacion = Double.MAX_VALUE;
        int alumnoMasRegular = -1;
        int peorNota3 = Integer.MAX_VALUE;
        int alumnoPeor3 = -1;

        for (int i = 0; i < clase.length; i++) {
            int suma = 0;
            int max = clase[i][0];
            int min = clase[i][0];

            for (int j = 0; j < clase[i].length; j++) {
                suma += clase[i][j];
                if (clase[i][j] > max) max = clase[i][j];
                if (clase[i][j] < min) min = clase[i][j];
            }

            double promedio = suma / 5.0;
            if (promedio > mejorPromedio) {
                mejorPromedio = promedio;
                mejorAlumno = i + 1;
            }

            double desviacion = max - min;
            if (desviacion < menorDesviacion) {
                menorDesviacion = desviacion;
                alumnoMasRegular = i + 1;
            }

            if (clase[i][2] < peorNota3) {
                peorNota3 = clase[i][2];
                alumnoPeor3 = i + 1;
            }
        }

        System.out.println("\nRanking Final");
        System.out.println("Mejor promedio: Alumno " + mejorAlumno + " con " + mejorPromedio);
        System.out.println("Más regular: Alumno " + alumnoMasRegular);
        System.out.println("Peor en la tercera prueba: Alumno " + alumnoPeor3 + " con " + peorNota3);
    }
}
