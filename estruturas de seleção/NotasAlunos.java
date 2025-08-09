//24. Faça um Programa para leitura de três notas parciais de um aluno. O programa deve
//calcular a média alcançada por aluno e presentar:

//◦ A mensagem "Aprovado", se a média for maior ou igual a 7, com a respectiva
//média alcançada;
//◦ A mensagem "Reprovado", se a média for menor do que 7, com a respectiva
//média alcançada;
//◦ A mensagem "Aprovado com Distinção", se a média for igual a 10.

import java.util.Scanner;

public class NotasAlunos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada das 3 notas
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2 + nota3) / 3;

        // Saída conforme a média
        System.out.printf("Média: %.2f\n", media);

        if (media == 10.0) {
            System.out.println("Aprovado com Distinção");
        } else if (media >= 7.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        scanner.close();
    }
}
