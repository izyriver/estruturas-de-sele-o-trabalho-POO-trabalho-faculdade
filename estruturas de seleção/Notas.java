//8. Faça um programa para a leitura de duas notas parciais de um aluno. O programa deve
//calcular a média alcançada pelo aluno e apresentar:
//o A mensagem "Aprovado", se a média alcançada for maior ou igual a sete;
//o A mensagem "Reprovado", se a média for menor do que sete;

import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura das duas notas
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2) / 2;

        // Exibição da média e verificação da situação do aluno
        System.out.println("Média do aluno: " + media);

        if (media >= 7.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        scanner.close();
    }
}
