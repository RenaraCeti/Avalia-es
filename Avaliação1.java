import java.util.Scanner;

public class Avaliação1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        double[] mediasBimestre = new double[4];

        double[] mediasSemestre = new double[2];

        System.out.println("=== Sistema Escolar ===");

        for (int i = 0; i < 8; i++) {

            System.out.print("Digite a nota " + (i + 1) + ": ");

            notas[i] = sc.nextDouble();

        }

        for (int i = 0; i < 4; i++) {

            mediasBimestre[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;

        }

        mediasSemestre[0] = (mediasBimestre[0] + mediasBimestre[1]) / 2;

        mediasSemestre[1] = (mediasBimestre[2] + mediasBimestre[3]) / 2;

        double mediaFinal = (mediasSemestre[0] + mediasSemestre[1]) / 2;

        System.out.println("\n=== RESULTADOS ===");

        for (int i = 0; i < 4; i++) {

            System.out.printf("%dº Bimestre: %.1f%n", (i + 1), mediasBimestre[i]);

            if (i == 1) System.out.printf("1º Semestre: %.1f%n--------------------%n", mediasSemestre[0]);

            if (i == 3) System.out.printf("2º Semestre: %.1f%n--------------------%n", mediasSemestre[1]);

        }

        System.out.printf("Média Final: %.1f%n", mediaFinal);

        sc.close();

    }

}