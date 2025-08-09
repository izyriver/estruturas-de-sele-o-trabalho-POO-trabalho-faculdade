//6. Faça um Programa que peça um número inteiro e se este número for par, transforme-o
//em impar e vice-versa.

import java.util.Scanner;

public class ParImpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário um número inteiro
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        // Verifica se o número é par ou ímpar e o transforma
        if (numero % 2 == 0) {
            numero += 1; // Se for par, transforma em ímpar
            System.out.println("O número é par. Convertido para ímpar: " + numero);
        } else {
            numero -= 1; // Se for ímpar, transforma em par
            System.out.println("O número é ímpar. Convertido para par: " + numero);
        }

        scanner.close();
    }
}
