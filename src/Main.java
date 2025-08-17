import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] votosCandidatos = new int[4];
        int votosNulos = 0;
        int votosBrancos = 0;
        int totalVotos = 0;
        int voto;

        System.out.println("Candidatos:");
        System.out.println("1 - José");
        System.out.println("2 - João");
        System.out.println("3 - Maria");
        System.out.println("4 - Ana");
        System.out.println("5 - Nulo");
        System.out.println("6 - Branco");

        while (true) {
            System.out.print("Digite o código do voto (0 para encerrar): ");
            voto = scanner.nextInt();

            if (voto == 0) {
                break;
            }

            switch (voto) {
                case 1:
                case 2:
                case 3:
                case 4:
                    votosCandidatos[voto - 1]++;
                    totalVotos++;
                    break;
                case 5:
                    votosNulos++;
                    totalVotos++;
                    break;
                case 6:
                    votosBrancos++;
                    totalVotos++;
                    break;
                default:
                    System.out.println("Código inválido!");
            }
        }

        System.out.println("\nResultado da eleição:");
        System.out.println("José: " + votosCandidatos[0] + " votos");
        System.out.println("João: " + votosCandidatos[1] + " votos");
        System.out.println("Maria: " + votosCandidatos[2] + " votos");
        System.out.println("Ana: " + votosCandidatos[3] + " votos");
        System.out.println("Votos nulos: " + votosNulos);
        System.out.println("Votos em branco: " + votosBrancos);

        if (totalVotos > 0) {
            double percNulos = (votosNulos * 100.0) / totalVotos;
            double percBrancos = (votosBrancos * 100.0) / totalVotos;
            System.out.printf("Percentual de votos nulos: %.2f%%\n", percNulos);
            System.out.printf("Percentual de votos em branco: %.2f%%\n", percBrancos);
        }
    }
}
