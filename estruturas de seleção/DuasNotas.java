//17. Faça um programa que lê as duas notas parciais obtidas por um aluno numa disciplina ao
//longo de um semestre, e calcule a sua média. A atribuição de conceitos obedece à tabela
//abaixo:
//Média de Aproveitamento Conceito
//Entre 9.0 e 10.0 A
//Entre 7.5 e 9.0 B
//Entre 6.0 e 7.5 C
//Entre 4.0 e 6.0 D
//Entre 4.0 e zero E

//O algoritmo deve mostrar na tela as notas, a média, o conceito correspondente e
//a mensagem “APROVADO” se o conceito for A, B ou C ou “REPROVADO” se o
//conceito for D ou E.

import java.util.Scanner;

public class DuasNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura das duas notas
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2) / 2.0;
        char conceito;
        String status;

        // Determinação do conceito e status
        if (media >= 9.0 && media <= 10.0) {
            conceito = 'A';
            status = "APROVADO";
        } else if (media >= 7.5 && media < 9.0) {
            conceito = 'B';
            status = "APROVADO";
        } else if (media >= 6.0 && media < 7.5) {
            conceito = 'C';
            status = "APROVADO";
        } else if (media >= 4.0 && media < 6.0) {
            conceito = 'D';
            status = "REPROVADO";
        } else if (media >= 0.0 && media < 4.0) {
            conceito = 'E';
            status = "REPROVADO";
        } else {
            // Caso a média seja inválida (fora do intervalo 0-10)
            System.out.println("Média inválida. Verifique as notas.");
            scanner.close(); // ← CORRETO aqui
            return;
        }

        // Exibição dos resultados
        System.out.println("RESULTADO:");
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + media);
        System.out.println("Conceito: " + conceito);
        System.out.println("Situação: " + status);

        scanner.close(); // ← FECHAMENTO aqui também está correto
    }
}
