//4. Faça um Programa que peça para entrar com um ano com 4 dígitos e determine se o
//mesmo é ou não bissexto.

import java.util.Scanner;

public class Bissexto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o ano ao usuário
        System.out.print("Digite um ano com 4 dígitos: ");
        int ano = scanner.nextInt();

        // Verifica se o ano tem 4 dígitos
        if (ano < 1000 || ano > 9999) {
            System.out.println("Erro: O ano deve conter exatamente 4 dígitos.");
        } else {
            // Verifica se o ano é bissexto
            if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
                System.out.println(ano + " é um ano bissexto.");
            } else {
                System.out.println(ano + " não é um ano bissexto.");
            }
        }

        scanner.close();
    }
}
