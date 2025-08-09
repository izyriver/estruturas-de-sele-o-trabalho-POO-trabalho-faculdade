//27. Faça um Programa que peça um número e informe se o número é inteiro ou decimal.
//Dica: utilize uma função de arredondamento.

import java.util.Scanner;

public class InteiroOuDecimal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário que insira um número
        System.out.print("Digite um número: ");
        double numero = scanner.nextDouble();

        // Verifica se o número é inteiro
        if (numero == Math.floor(numero)) {
            System.out.println("O número é inteiro.");
        } else {
            System.out.println("O número é decimal.");
        }

        scanner.close();
    }
}
