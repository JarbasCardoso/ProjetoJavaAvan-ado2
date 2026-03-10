package primeiro_exemplo;

import java.util.Locale;
import java.util.Scanner;

public class CalculoIMCProva {

    public static void main(String[] args) {

        // Para garantir ponto como separador decimal, se você quiser usar 1.75 em vez de 1,75
        // (No Windows/BR, às vezes o usuário digita vírgula. Vamos tratar isso também.)
        Locale.setDefault(Locale.US);

        Scanner entrada = new Scanner(System.in);

        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            System.out.println("\n=== CADASTRO E IMC ===");

            // 1) Nome (não vazio)
            String nome = lerTextoNaoVazio(entrada, "Digite seu nome: ");

            // 2) Sexo (M/F) - valida
            String sexo = lerSexo(entrada, "Digite seu sexo (M/F): ");

            // 3) Idade - valida (0 a 130)
            int idade = lerIntIntervalo(entrada, "Digite sua idade (0 a 130): ", 0, 130);

            // 4) Peso - valida (maior que 0)
            double peso = lerDoubleMaiorQueZero(entrada, "Digite seu peso em kg (ex: 72.5): ");

            // 5) Altura - valida (maior que 0)
            double altura = lerDoubleMaiorQueZero(entrada, "Digite sua altura em metros (ex: 1.75): ");

            // Cálculo do IMC
            double imc = peso / (altura * altura);

            // Classificação do IMC com if/else if/else
            String classificacao;

            if (imc < 18.5) {
                classificacao = "Baixo Peso";
            } else if (imc <= 24.9) {
                classificacao = "Peso Normal (Eutrofia)";
            } else if (imc <= 29.9) {
                classificacao = "Sobrepeso";
            } else if (imc <= 34.9) {
                classificacao = "Obesidade Grau I";
            } else if (imc <= 39.9) {
                classificacao = "Obesidade Grau II";
            } else {
                classificacao = "Obesidade Grau III (Mórbida)";
            }

            // Saída
            System.out.println("\n=== RESULTADO ===");
            System.out.println("Nome: " + nome);
            System.out.println("Sexo: " + sexo);
            System.out.println("Idade: " + idade);
            System.out.printf("Peso: %.2f kg\n", peso);
            System.out.printf("Altura: %.2f m\n", altura);
            System.out.printf("IMC: %.2f kg/m²\n", imc);
            System.out.println("Classificação: " + classificacao);

            // Pergunta se quer repetir
            continuar = lerTextoNaoVazio(entrada, "\nDeseja testar outro caso? (S/N): ");
            while (!continuar.equalsIgnoreCase("S") && !continuar.equalsIgnoreCase("N")) {
                continuar = lerTextoNaoVazio(entrada, "Digite apenas S ou N: ");
            }
        }

        System.out.println("\nFim.");
        entrada.close();
    }

    // =========================
    // FUNÇÕES DE LEITURA/VALIDAÇÃO
    // =========================

    // Lê texto não vazio
    private static String lerTextoNaoVazio(Scanner entrada, String mensagem) {
        String texto;
        while (true) {
            System.out.print(mensagem);
            texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Entrada inválida. Não pode ficar vazio.");
        }
    }

    // Lê sexo M/F
    private static String lerSexo(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String sexo = entrada.nextLine().trim().toUpperCase();

            if (sexo.equals("M") || sexo.equals("F")) {
                return sexo;
            }
            System.out.println("Sexo inválido. Digite M ou F.");
        }
    }

    // Lê int dentro de intervalo
    private static int lerIntIntervalo(Scanner entrada, String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            String s = entrada.nextLine().trim();

            try {
                int valor = Integer.parseInt(s);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Valor fora do intervalo (" + min + " a " + max + ").");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    // Lê double maior que zero (aceita vírgula ou ponto)
    private static double lerDoubleMaiorQueZero(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String s = entrada.nextLine().trim();

            // Aceita vírgula, convertendo para ponto
            s = s.replace(',', '.');

            try {
                double valor = Double.parseDouble(s);
                if (valor > 0) {
                    return valor;
                }
                System.out.println("Valor inválido. Deve ser maior que 0.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número válido (ex: 72.5).");
            }
        }
    }
}