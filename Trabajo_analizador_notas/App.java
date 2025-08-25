import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        // Demo rápida
        AnalizadorDeNotas analizador = new AnalizadorDeNotas(5, 3);
        analizador.imprimirMatriz();

        System.out.println("\nPromedios (no optimizado): " + Arrays.toString(analizador.calcularPromediosEstudiantes()));
        System.out.println("Promedios (optimizado):     " + Arrays.toString(analizador.calcularPromediosEstudiantesOptimizado()));

        System.out.println("Promedio Eval 1: " + analizador.calcularPromedioEvaluacion(0));
        System.out.println("Varianza Eval 1: " + analizador.calcularVarianzaEvaluacion(0));

        int rutMaxEval1 = analizador.encontrarMaximo(0);
        System.out.println("RUT con máximo en Eval 1: " + rutMaxEval1);

        String[] subset = new String[] {"Eval1", "Eval2"};
        System.out.println("Promedio subset (Eval1, Eval2): " + Arrays.toString(analizador.calcularPromedioEvaluaciones(subset)));
    }
}

