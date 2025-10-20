import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] notas = new double[8];

        System.out.println("=== SISTEMA ESCOLAR ===");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais
        double[] bimestres = new double[4];
        for (int i = 0; i < 4; i++) {
            bimestres[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2.0;
        }

        // Cálculo das médias semestrais
        double semestre1 = (bimestres[0] + bimestres[1]) / 2.0;
        double semestre2 = (bimestres[2] + bimestres[3]) / 2.0;

        // Cálculo da média final
        double mediaFinal = (semestre1 + semestre2) / 2.0;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f%n", i + 1, bimestres[i]);
        }
        System.out.printf("Média do 1º semestre: %.2f%n", semestre1);
        System.out.printf("Média do 2º semestre: %.2f%n", semestre2);
        System.out.printf("MÉDIA FINAL: %.2f%n", mediaFinal);

        // Situação do aluno
        if (mediaFinal >= 7) {
            System.out.println("Situação: Aprovado ✅");
        } else if (mediaFinal >= 5) {
            System.out.println("Situação: Recuperação ⚠️");
        } else {
            System.out.println("Situação: Reprovado ❌");
        }

        input.close();
    }
}
