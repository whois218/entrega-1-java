import java.util.*;

public class CodeChadsAcademy {
    public static void main(String[] args) {

        // ---------- 1RA PARTE: Notas ----------
        // Primeras 3 notas precargadas
        int nota1 = 80;
        int nota2 = 55;
        int nota3 = 90;

        // Nota 4
        int nota4;
        if (nota2 < 60) {
            nota4 = 100;  // hizo trabajo extra
        } else {
            nota4 = nota2;
        }

        // Nota 5
        int nota5;
        if (nota1 + nota3 > 150) {
            nota5 = 95;
        } else {
            nota5 = 70;
        }

        int[] notas = {nota1, nota2, nota3, nota4, nota5};

        // ---------- 2DA PARTE ----------

        // 1. Verificar si aprobó todas
        int aprobadas = 0;
        for (int n : notas) {
            if (n >= 60) aprobadas++;
        }
        if (aprobadas == 5) {
            System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
        } else if (aprobadas == 0) {
            System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
        } else {
            System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
        }

        // 2. Mayor variación entre pruebas consecutivas
        int mayorSalto = 0;
        int prueba = 0;
        for (int i = 0; i < notas.length - 1; i++) {
            int diff = Math.abs(notas[i + 1] - notas[i]);
            if (diff > mayorSalto) {
                mayorSalto = diff;
                prueba = i + 1; // índice humano (empieza en 1)
            }
        }
        System.out.println("Mayor salto fue de " + mayorSalto + " puntos entre la prueba " + prueba + " y la prueba " + (prueba + 1) + ".");

        // 3. Bonus por progreso
        boolean progresivo = true;
        for (int i = 0; i < notas.length - 1; i++) {
            if (notas[i + 1] <= notas[i]) {
                progresivo = false;
                break;
            }
        }
        if (progresivo) {
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento ");
        }

        // 4. Mostrar notas ordenadas de mayor a menor (sin sort)
        int[] notasOrdenadas = Arrays.copyOf(notas, notas.length);
        for (int i = 0; i < notasOrdenadas.length; i++) {
            for (int j = i + 1; j < notasOrdenadas.length; j++) {
                if (notasOrdenadas[j] > notasOrdenadas[i]) {
                    int aux = notasOrdenadas[i];
                    notasOrdenadas[i] = notasOrdenadas[j];
                    notasOrdenadas[j] = aux;
                }
            }
        }
        System.out.print("Notas ordenadas de mayor a menor: ");
        for (int n : notasOrdenadas) {
            System.out.print(n + " ");
        }
        System.out.println();

        // 5. Evaluación final por nivel
        int total = 0;
        for (int n : notas) total += n;
        if (total < 250) {
            System.out.println("Normie total");
        } else if (total <= 349) {
            System.out.println("Soft Chad");
        } else if (total <= 449) {
            System.out.println("Chad");
        } else {
            System.out.println("Stone Chad definitivo ");
        }

        // ---------- 3RA PARTE: Ranking entre varios alumnos ----------
        // Cada alumno tiene sus 5 notas
        int[][] clase = {
                {80, 55, 90, 100, 95},   // Alumno 1
                {60, 70, 65, 70, 70},    // Alumno 2
                {90, 95, 85, 95, 95},    // Alumno 3
                {40, 50, 30, 100, 70}    // Alumno 4
        };

        double mejorPromedio = -1;
        int alumnoTop = -1;

        double menorDesviacion = Double.MAX_VALUE;
        int alumnoRegular = -1;

        int peorTerceraNota = 101;
        int alumnoPeorTercera = -1;

        for (int i = 0; i < clase.length; i++) {
            int suma = 0;
            int max = 0, min = 100;
            for (int j = 0; j < clase[i].length; j++) {
                int nota = clase[i][j];
                suma += nota;
                if (nota > max) max = nota;
                if (nota < min) min = nota;
            }

            double promedio = suma / 5.0;
            if (promedio > mejorPromedio) {
                mejorPromedio = promedio;
                alumnoTop = i + 1;
            }

            double desviacion = max - min;
            if (desviacion < menorDesviacion) {
                menorDesviacion = desviacion;
                alumnoRegular = i + 1;
            }

            if (clase[i][2] < peorTerceraNota) {
                peorTerceraNota = clase[i][2];
                alumnoPeorTercera = i + 1;
            }
        }

        System.out.println("\n--- Ranking Final ---");
        System.out.println("Alumno con mejor promedio: Alumno " + alumnoTop + " (" + mejorPromedio + ")");
        System.out.println("Alumno más regular: Alumno " + alumnoRegular);
        System.out.println("Peor rendimiento en la tercera prueba: Alumno " + alumnoPeorTercera + " (" + peorTerceraNota + ")");
    }
}