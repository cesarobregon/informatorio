public class ChadQuestRPG {
    public static void main(String[] args) {
        int[] puntosPorMision = new int[5];
        int total = 0;

        puntosPorMision[0] = 50;  
        puntosPorMision[1] = 80;  
        puntosPorMision[2] = 60;  

        //misión 4 y 5
        puntosPorMision[3] = 120; 
        puntosPorMision[4] = 100;

        //total de puntos
        for (int i = 0; i < puntosPorMision.length; i++) {
            total += puntosPorMision[i];
        }

        //determinar si es Chad
        if (total > 300) {
            System.out.println("¡Felicidades! Sos un verdadero Chad del RPG");
        } else {
            System.out.println("Te falta entrenamiento, joven aprendiz...");
        }

        //misión con más puntos
        int maxPuntos = puntosPorMision[0];
        int indiceMax = 0;
        int minPuntos = puntosPorMision[0];
        int indiceMin = 0;

        for (int i = 1; i < puntosPorMision.length; i++) {
            if (puntosPorMision[i] > maxPuntos) {
                maxPuntos = puntosPorMision[i];
                indiceMax = i;
            }
            if (puntosPorMision[i] < minPuntos) {
                minPuntos = puntosPorMision[i];
                indiceMin = i;
            }
        }
        System.out.println("Tu mejor desempeño fue en la misión " + (indiceMax + 1) + " con " + maxPuntos + " puntos.");

        //verificar si hay misiones fallidas
        boolean fallo = false;
        for (int puntos : puntosPorMision) {
            if (puntos == 0) {
                fallo = true;
                break;
            }
        }
        if (fallo) {
            System.out.println("Fallaste al menos una misión. Que el backend te tenga piedad...");
        }

        //determinar si fue constante:
        if ((maxPuntos - minPuntos) < 20) {
            System.out.println("¡Ejecución constante! Sos el sueño de un arquitecto de software.");
        }

        //cuántas misiones superaron los 75 puntos
        int contadorChad = 0;
        for (int puntos : puntosPorMision) {
            if (puntos > 75) {
                contadorChad++;
            }
        }
        if (contadorChad >= 3) {
            System.out.println("Nivel desbloqueado: Mini Stone Chad");
        }

        //mostrar tabla de resultados
        System.out.println("\n Tabla de puntuación final ");
        int acumulado = 0;
        System.out.printf("%-10s %-10s %-15s\n", "Misión", "Puntos", "Acumulado");
        for (int i = 0; i < puntosPorMision.length; i++) {
            acumulado += puntosPorMision[i];
            System.out.printf("%-10d %-10d %-15d\n", (i + 1), puntosPorMision[i], acumulado);
        }
        System.out.println("-----------------------------------");
        System.out.println("Total Final: " + total);
    }
}
