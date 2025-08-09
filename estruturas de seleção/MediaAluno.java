//16. Altere o programa que calcula a média do aluno, e mostre a mensagem de acordo com a
//média. De 0 a 3 - Reprovado, de 3 a 6.9 - Em Exame, de 7 a 10 - Aprovado

import java.util.Scanner;

public class MediaAluno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada das notas
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2) / 2;

        // Exibição da média
        System.out.printf("Média do aluno:", media);

        // Verificação da situação
        if (media >= 0 && media <= 3) {
            System.out.println("Situação: Reprovado");
        } else if (media > 3 && media < 7) {
            System.out.println("Situação: Em Exame");
        } else if (media >= 7 && media <= 10) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Média inválida. Verifique as notas inseridas.");
        }

        scanner.close();
    }
}
