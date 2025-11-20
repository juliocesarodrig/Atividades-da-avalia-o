import java.util.Scanner;

/**
 * Atividade 01 - Simulando um sistema escolar, crie um algoritmo
 * em Java que receba do aluno as 8 notas anuais. O algoritmo deve
 * calcular as médias bimestrais, as médias semestrais, e a média
 * final.
 * Ao final dos cálculos, o algoritmo deve apresentar os resultados de
 * forma clara.
 */
public class Atividade01 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====================================================");
        System.out.println("ATIVIDADE 01: Cálculo de Médias Escolares");
        System.out.println("=====================================================");

        double[] notas = new double[8];
        System.out.println("Por favor, insira as 8 notas anuais:");

        for (int i = 0; i < 8; i++) {
            // Determina o número do bimestre (1 a 4) e a nota dentro do bimestre (1 ou 2)
            int bimestre = (i / 2) + 1;
            int notaNoBimestre = (i % 2) + 1;

            System.out.printf("Nota %d (Bimestre %d, Nota %d): ", i + 1, bimestre, notaNoBimestre);
            
            // Loop para garantir que a entrada seja um número válido
            while (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida. Por favor, insira um número.");
                scanner.next(); // descarta a entrada inválida
                System.out.printf("Nota %d (Bimestre %d, Nota %d): ", i + 1, bimestre, notaNoBimestre);
            }
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das Médias Bimestrais
        double mediaBim1 = (notas[0] + notas[1]) / 2.0;
        double mediaBim2 = (notas[2] + notas[3]) / 2.0;
        double mediaBim3 = (notas[4] + notas[5]) / 2.0;
        double mediaBim4 = (notas[6] + notas[7]) / 2.0;

        // Cálculo das Médias Semestrais
        double mediaSem1 = (mediaBim1 + mediaBim2) / 2.0;
        double mediaSem2 = (mediaBim3 + mediaBim4) / 2.0;

        // Cálculo da Média Final
        double mediaFinal = (mediaSem1 + mediaSem2) / 2.0;

        // Apresentação dos Resultados
        System.out.println("\n--- Resultados da Atividade 01 ---");
        System.out.printf("1º Bimestre: %.1f\n", mediaBim1);
        System.out.printf("2º Bimestre: %.1f\n", mediaBim2);
        System.out.printf("1º Semestre: %.1f\n", mediaSem1);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f\n", mediaBim3);
        System.out.printf("4º Bimestre: %.1f\n", mediaBim4);
        System.out.printf("2º Semestre: %.1f\n", mediaSem2);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);
        System.out.println("=====================================================");

        scanner.close();
    }
}
