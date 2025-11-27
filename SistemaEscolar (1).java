import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double[] notas = new double[8];
        
        // Recebendo as notas do aluno
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }
        
        // Cálculo das médias bimestrais
        double media1Bimestre = (notas[0] + notas[1]) / 2;
        double media2Bimestre = (notas[2] + notas[3]) / 2;
        
        // Cálculo das médias semestrais
        double media1Semestre = media1Bimestre;
        double media2Semestre = (notas[4] + notas[5]) / 2;
        
        // Cálculo da média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;
        
        // Exibindo os resultados
        System.out.printf("Práticas\n\n");
        System.out.printf("1o Bimestre: %.1f\n", media1Bimestre);
        System.out.printf("2o Bimestre: %.1f\n", media2Bimestre);
        System.out.printf("1o Semestre: %.1f\n", media1Semestre);
        System.out.println("----------------------");
        System.out.printf("3o Bimestre: %.1f\n", notas[4]);
        System.out.printf("4o Bimestre: %.1f\n", notas[5]);
        System.out.printf("2o Semestre: %.1f\n", media2Semestre);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);
        
        scanner.close();
    }
}