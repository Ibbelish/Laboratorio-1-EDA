import java.util.Random;
import java.util.Arrays;

public class AnalizadorDeNotas {

    private double[][] notas;
    private String[] evaluaciones;
    private int[] rut;  // IDs de estudiantes
    private int cantEstudiantes;
    private int cantEvaluaciones;

    // Optimización
    private double[] promediosEstudiantes;
    private double[] promedioEvaluaciones;

    // Constructor básico
    public AnalizadorDeNotas(int estudiantes, int evaluaciones) {
        this.cantEstudiantes = estudiantes;
        this.cantEvaluaciones = evaluaciones;
        this.notas = new double[estudiantes][evaluaciones];
        this.evaluaciones = new String[evaluaciones];
        this.rut = new int[estudiantes];
        this.promediosEstudiantes = new double[estudiantes];
        this.promedioEvaluaciones = new double[evaluaciones];

        Random rand = new Random();
        for (int i = 0; i < estudiantes; i++) {
            rut[i] = 1000 + i; // IDs simples
            for (int j = 0; j < evaluaciones; j++) {
                double n = rand.nextDouble() * 7.0; // notas 0..7
                notas[i][j] = truncar(n, 1);
            }
        }

        for (int j = 0; j < evaluaciones; j++) {
            this.evaluaciones[j] = "Eval" + (j + 1);
        }
        recomputarPromedios();
    }

    // ----- Métodos solicitados -----

    public double calcularPromedioEstudiante(int numEstudiante) {
        double suma = 0;
        for (int j = 0; j < cantEvaluaciones; j++) {
            suma += notas[numEstudiante][j];
        }
        return truncar(suma / cantEvaluaciones, 1);
    }

    public double calcularPromedioEvaluacion(int index) {
        double suma = 0;
        for (int i = 0; i < cantEstudiantes; i++) {
            suma += notas[i][index];
        }
        return truncar(suma / cantEstudiantes, 1);
    }

    public double calcularVarianzaEvaluacion(int index) {
        double promedio = calcularPromedioEvaluacion(index);
        double suma = 0;
        for (int i = 0; i < cantEstudiantes; i++) {
            suma += Math.pow(notas[i][index] - promedio, 2);
        }
        return truncar(suma / cantEstudiantes, 1);
    }

    public double[] calcularPromediosEstudiantes() {
        double[] res = new double[cantEstudiantes];
        for (int i = 0; i < cantEstudiantes; i++) {
            res[i] = calcularPromedioEstudiante(i);
        }
        return res;
    }

    public double[] calcularVarianzaEstudiantes() {
        double[] var = new double[cantEstudiantes];
        for (int i = 0; i < cantEstudiantes; i++) {
            double prom = calcularPromedioEstudiante(i);
            double suma = 0;
            for (int j = 0; j < cantEvaluaciones; j++) {
                suma += Math.pow(notas[i][j] - prom, 2);
            }
            var[i] = truncar(suma / cantEvaluaciones, 1);
        }
        return var;
    }

    public double[] calcularPromedioEvaluaciones(String[] evaluacionesSeleccionadas) {
        double[] res = new double[cantEstudiantes];
        for (int i = 0; i < cantEstudiantes; i++) {
            double suma = 0;
            int count = 0;
            for (String eval : evaluacionesSeleccionadas) {
                for (int j = 0; j < cantEvaluaciones; j++) {
                    if (this.evaluaciones[j].equals(eval)) {
                        suma += notas[i][j];
                        count++;
                    }
                }
            }
            res[i] = truncar(suma / count, 1);
        }
        return res;
    }

    public int encontrarMaximo(int index) {
        double maxNota = -1;
        int estudianteID = -1;
        for (int i = 0; i < cantEstudiantes; i++) {
            if (notas[i][index] > maxNota) {
                maxNota = notas[i][index];
                estudianteID = rut[i];
            }
        }
        return estudianteID;
    }

    // ----- Optimización -----
    public double[] calcularPromediosEstudiantesOptimizado() {
        for (int i = 0; i < cantEstudiantes; i++) {
            promediosEstudiantes[i] = calcularPromedioEstudiante(i);
        }
        return promediosEstudiantes;
    }

    public double[] calcularPromedioEvaluacionesOptimizado() {
        for (int j = 0; j < cantEvaluaciones; j++) {
            promedioEvaluaciones[j] = calcularPromedioEvaluacion(j);
        }
        return promedioEvaluaciones;
    }

    // ----- Helpers -----
    private double truncar(double valor, int decimales) {
        double factor = Math.pow(10, decimales);
        return Math.floor(valor * factor) / factor;
    }

    private void recomputarPromedios() {
        for (int i = 0; i < cantEstudiantes; i++) {
            promediosEstudiantes[i] = calcularPromedioEstudiante(i);
        }
        for (int j = 0; j < cantEvaluaciones; j++) {
            promedioEvaluaciones[j] = calcularPromedioEvaluacion(j);
        }
    }

    public void imprimirMatriz() {
        for (int i = 0; i < cantEstudiantes; i++) {
            System.out.print("RUT " + rut[i] + " -> ");
            for (int j = 0; j < cantEvaluaciones; j++) {
                System.out.print(notas[i][j] + " ");
            }
            System.out.println();
        }
    }
}
