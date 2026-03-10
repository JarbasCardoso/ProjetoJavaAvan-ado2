package primeirocaso;

import java.util.Scanner;

public class CalculoIMC {

    public static void main(String[] args) {

        // Criando objeto Scanner para entrada de dados
        Scanner entrada = new Scanner(System.in);

        // ===== ENTRADA DE DADOS =====
        System.out.print("Digite seu nome: ");
        String nome = entrada.nextLine();

        System.out.print("Digite seu sexo (M/F): ");
        String sexo = entrada.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();

        System.out.print("Digite seu peso (kg): ");
        double peso = entrada.nextDouble();

        System.out.print("Digite sua altura (metros): ");
        double altura = entrada.nextDouble();

        // ===== CÁLCULO DO IMC =====
        double imc = peso / (altura * altura);

        // ===== CLASSIFICAÇÃO =====
        String classificacao;

        if (imc < 18.5) {
            classificacao = "Baixo Peso, procure orientação";
        } 
        else if (imc >= 18.5 && imc <= 24.9) {
            classificacao = "Peso Normal (Eutrofia), parabéns";
        } 
        else if (imc >= 25.0 && imc <= 29.9) {
            classificacao = "Sobrepeso , busque orientação"
            		
            		;
        } 
        else if (imc >= 30.0 && imc <= 34.9) {
            classificacao = "Obesidade Grau I";
        } 
        else if (imc >= 35.0 && imc <= 39.9) {
            classificacao = "Obesidade Grau II";
        } 
        else {
            classificacao = "Obesidade Grau III (Mórbida)";
        }

        // ===== SAÍDA =====
        System.out.println("\n===== RESULTADO =====");
        System.out.println("Nome: " + nome);
        System.out.println("Sexo: " + sexo);
        System.out.println("Idade: " + idade + " anos");
        System.out.printf("IMC: %.2f\n", imc);
        System.out.println("Classificação: " + classificacao);

        entrada.close();
    }
}