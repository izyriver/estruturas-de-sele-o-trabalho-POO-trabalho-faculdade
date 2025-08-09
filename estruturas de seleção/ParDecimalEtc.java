//28. Faça um Programa que leia 2 números e em seguida pergunte ao usuário qual operação
//ele deseja realizar. O resultado da operação deve ser acompanhado de uma frase que diga
//se o número é:

//o par ou ímpar;
//o positivo ou negativo;
//o inteiro ou decimal.

import java.util.Scanner;

public class ParDecimalEtc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura dos números
        System.out.print("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();

        // Escolha da operação
        System.out.println("Escolha a operação (+, -, *, /): ");
        char operacao = scanner.next().charAt(0);

        double resultado = 0;
        boolean operacaoValida = true;

        switch (operacao) {
            case '+':
                resultado = numero1 + numero2;
                break;
            case '-':
                resultado = numero1 - numero2;
                break;
            case '*':
                resultado = numero1 * numero2;
                break;
            case '/':
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    System.out.println("Erro: divisão por zero!");
                    operacaoValida = false;
                }
                break;
            default:
                System.out.println("Operação inválida.");
                operacaoValida = false;
        }

        // Verificações
        if (operacaoValida) {
            System.out.println("\nResultado da operação: " + resultado);

            // Par ou ímpar (apenas se for inteiro)
            if (resultado % 2 == 0) {
                System.out.println("O número é par.");
            } else if (resultado % 2 != 0 && resultado == (int) resultado) {
                System.out.println("O número é ímpar.");
            } else {
                System.out.println("O número não é inteiro, portanto não pode ser classificado como par ou ímpar.");
            }

            // Positivo ou negativo
            if (resultado > 0) {
                System.out.println("O número é positivo.");
            } else if (resultado < 0) {
                System.out.println("O número é negativo.");
            } else {
                System.out.println("O número é zero (neutro).");
            }

            // Inteiro ou decimal
            if (resultado == (int) resultado) {
                System.out.println("O número é inteiro.");
            } else {
                System.out.println("O número é decimal.");
            }
        }

        scanner.close();
    }
}
