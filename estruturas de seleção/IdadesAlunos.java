//23. Faça um Programa para ler três idades de alunos e seguir as seguintes instruções:
//◦ Se a média de idade dos alunos é inferior de 25, apresentar a mensagem
//"Turma Jovem";
//◦ Se a média de idade dos alunos é entre 25 e 40, apresentar a mensagem
//"Turma Adulta";
//◦ Se a média de idade dos alunos é acima de 40 anos, apresentar a
//mensagem "Turma Idosa".

import java.util.Scanner;

public class IdadesAlunos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada das idades
        System.out.print("Digite a idade do primeiro aluno: ");
        int idade1 = scanner.nextInt();

        System.out.print("Digite a idade do segundo aluno: ");
        int idade2 = scanner.nextInt();

        System.out.print("Digite a idade do terceiro aluno: ");
        int idade3 = scanner.nextInt();

        // Cálculo da média
        double media = (idade1 + idade2 + idade3) / 3.0;

        // Classificação da turma
        if (media < 25) {
            System.out.println("Turma Jovem");
        } else if (media <= 40) {
            System.out.println("Turma Adulta");
        } else {
            System.out.println("Turma Idosa");
        }

        scanner.close();
    }
}
