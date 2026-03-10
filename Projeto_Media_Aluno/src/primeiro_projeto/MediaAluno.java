package primeiro_projeto;

import java.util.Scanner;

public class MediaAluno {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        extracted(entrada);

        System.out.print("Primeira nota: ");
        double Ciclo1 = entrada.nextDouble();

        System.out.print("Segunda nota: ");
        double Ciclo2 = entrada.nextDouble();

        System.out.print("Terceira nota: ");
        double Ciclo3 = entrada.nextDouble();

        double media = (   Ciclo1 +  Ciclo2 +  Ciclo3) / 3;

        String situacao;

        if (media >= 7) {
            situacao = "Aprovado";
        } else if (media >= 5) {
            situacao = "Recuperação";
        } else {
            situacao = "Reprovado";
        }

        System.out.printf("\nMédia: %.2f\n", media);
        System.out.println("Situação: " + situacao);

        entrada.close();
    }

	private static void extracted(Scanner entrada) {
		System.out.print("Digite o nome do aluno: ");
        String nome = entrada.nextLine();
	}
}