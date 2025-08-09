//25. Faça um Programa para um caixa eletrônico. O programa deverá perguntar ao usuário a
//valor do saque e depois informar quantas notas de cada valor serão fornecidas. As notas
//disponíveis serão as de 1, 5, 10, 50 e 100 reais. O valor mínimo é de 10 reais e o máximo de
//600 reais. O programa não deve se preocupar com a quantidade de notas existentes na
//máquina.
//Exemplo 1: Para sacar a quantia de 256 reais, o programa fornece duas notas de 100, uma
//nota de 50, uma nota de 5 e uma nota de 1;
//Exemplo 2: Para sacar a quantia de 399 reais, o programa fornece três notas de 100, uma
//nota de 50, quatro notas de 10, uma nota de 5 e quatro notas de 1.

import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor para saque (entre R$10 e R$600): ");
        int valor = scanner.nextInt();

        if (valor < 10 || valor > 600) {
            System.out.println("Valor inválido! O saque deve ser entre R$10 e R$600.");
        } else {
            int original = valor;

            int notas100 = valor / 100;
            valor = valor % 100;

            int notas50 = valor / 50;
            valor = valor % 50;

            int notas10 = valor / 10;
            valor = valor % 10;

            int notas5 = valor / 5;
            valor = valor % 5;

            int notas1 = valor;

            System.out.println("\nPara sacar R$" + original + " você receberá:");
            if (notas100 > 0) System.out.println(notas100 + " nota(s) de R$100");
            if (notas50 > 0) System.out.println(notas50 + " nota(s) de R$50");
            if (notas10 > 0) System.out.println(notas10 + " nota(s) de R$10");
            if (notas5 > 0) System.out.println(notas5 + " nota(s) de R$5");
            if (notas1 > 0) System.out.println(notas1 + " nota(s) de R$1");
        }

        scanner.close();
    }
}
