import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestres = new double[4];
        double[] mediasSemestres = new double[2];
        double mediaFinal;


        System.out.println("=== Sistema Escolar ===");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }


        for (int i = 0; i < 4; i++) {
            mediasBimestres[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }


        mediasSemestres[0] = (mediasBimestres[0] + mediasBimestres[1]) / 2;
        mediasSemestres[1] = (mediasBimestres[2] + mediasBimestres[3]) / 2;


        mediaFinal = (mediasSemestres[0] + mediasSemestres[1]) / 2;


        System.out.printf("%n1º Bimestre: %.1f%n", mediasBimestres[0]);
        System.out.printf("2º Bimestre: %.1f%n", mediasBimestres[1]);
        System.out.printf("1º Semestre: %.1f%n%n", mediasSemestres[0]);

        System.out.printf("3º Bimestre: %.1f%n", mediasBimestres[2]);
        System.out.printf("4º Bimestre: %.1f%n", mediasBimestres[3]);
        System.out.printf("2º Semestre: %.1f%n%n", mediasSemestres[1]);

        System.out.printf("Média Final: %.1f%n", mediaFinal);

        sc.close();
    }
}
