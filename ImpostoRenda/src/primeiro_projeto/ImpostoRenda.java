package primeiro_projeto;

import java.util.Scanner;

public class ImpostoRenda {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Salário: ");
        double salario = entrada.nextDouble();

        double imposto;
        double aliquota;

        if (salario <= 2000) {
            aliquota = 0;
        } else if (salario <= 3500) {
            aliquota = 0.075;
        } else if (salario <= 5000) {
            aliquota = 0.15;
        } else {
            aliquota = 0.275;
        }

        imposto = salario * aliquota;

        System.out.printf("Imposto devido: %.2f\n", imposto);

        entrada.close();
    }
}
