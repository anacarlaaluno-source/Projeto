import java.util.Scanner;

public class Projeto1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];

        System.out.println("Informe as 8 notas anuais do aluno:");

        
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
        
        double[] mediaBimestral = new double[4];
        for (int i = 0; i < 4; i++) {
            mediaBimestral[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }
        
        double[] mediaSemestral = new double[2];
        mediaSemestral[0] = (mediaBimestral[0] + mediaBimestral[1]) / 2;
        mediaSemestral[1] = (mediaBimestral[2] + mediaBimestral[3]) / 2;

        
        double mediaFinal = (mediaSemestral[0] + mediaSemestral[1]) / 2;


        System.out.println("\nMédias Bimestrais:"); 
         for (int i = 0; i < 4; i++) {
            System.out.printf("Bimestre %d: %.2f\n", i + 1, mediaBimestral[i]);
        }

        
        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < 2; i++) {
            System.out.printf("Semestre %d: %.2f\n", i + 1, mediaSemestral[i]);
        }
        System.out.printf("\nMédia Final: %.2f\n", mediaFinal); 
        sc.close();
    }
}
