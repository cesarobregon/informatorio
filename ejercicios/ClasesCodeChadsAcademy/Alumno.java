package ClasesCodeChadsAcademy;

public class Alumno {
    private int[] notas;

    public Alumno(int[] notas) {
        this.notas = notas;
    }

    public int[] getNotas() {
        return notas;
    }

    public double getPromedio() {
        int suma = 0;
        for (int n : notas) suma += n;
        return suma / (double) notas.length;
    }

    public boolean aproboTodas() {
        for (int n : notas) {
            if (n < 60) return false;
        }
        return true;
    }

    public boolean reproboTodas() {
        for (int n : notas) {
            if (n >= 60) return false;
        }
        return true;
    }

    public int getMayorSalto() {
        int mayorSalto = 0;
        for (int i = 0; i < notas.length - 1; i++) {
            int salto = Math.abs(notas[i + 1] - notas[i]);
            if (salto > mayorSalto) mayorSalto = salto;
        }
        return mayorSalto;
    }

    public boolean esProgresivo() {
        for (int i = 0; i < notas.length - 1; i++) {
            if (notas[i + 1] <= notas[i]) return false;
        }
        return true;
    }

    public int getMaximaNota() {
        int max = notas[0];
        for (int n : notas) if (n > max) max = n;
        return max;
    }

    public int getMinimaNota() {
        int min = notas[0];
        for (int n : notas) if (n < min) min = n;
        return min;
    }

    public double getDesviacion() {
        return getMaximaNota() - getMinimaNota();
    }

    public void mostrarNotasOrdenadas() {
        int[] copia = notas.clone();
        for (int i = 0; i < copia.length - 1; i++) {
            for (int j = i + 1; j < copia.length; j++) {
                if (copia[j] > copia[i]) {
                    int temp = copia[i];
                    copia[i] = copia[j];
                    copia[j] = temp;
                }
            }
        }
        System.out.print("Notas ordenadas de mayor a menor: ");
        for (int n : copia) System.out.print(n + " ");
        System.out.println();
    }

    public int getNota(int indice) {
        return notas[indice];
    }
}

