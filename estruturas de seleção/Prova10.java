//33. Tendo em uma prova com 10 questões o seguinte gabarito (a,a,b,b,c,c,d,d,e,e) crie uma
//página que peça os resultados das questões assinaladas pelo candidato e ao final mostre as
//respostas dadas e o resultado conforme o exemplo abaixo:
//Q1 : a : Correto
//Q2: b : Errada, resposta correta (a)

import java.util.Scanner;

public class Prova10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Gabarito oficial
        char[] gabarito = {'a', 'a', 'b', 'b', 'c', 'c', 'd', 'd', 'e', 'e'};
        char[] respostasCandidato = new char[10];

        System.out.println("Digite as respostas do candidato (a, b, c, d ou e):");

        // Leitura das respostas do candidato
        for (int i = 0; i < 10; i++) {
            System.out.print("Questão " + (i + 1) + ": ");
            String resposta = scanner.next().toLowerCase(); // Aceita A a E, transforma em minúsculo
            while (resposta.length() != 1 || resposta.charAt(0) < 'a' || resposta.charAt(0) > 'e') {
                System.out.print("Resposta inválida. Digite novamente (a, b, c, d ou e): ");
                resposta = scanner.next().toLowerCase();
            }
            respostasCandidato[i] = resposta.charAt(0);
        }

        System.out.println("\nResultado:");
        
        // Comparação e exibição do resultado
        for (int i = 0; i < 10; i++) {
            char respostaCandidato = respostasCandidato[i];
            char respostaCorreta = gabarito[i];
            if (respostaCandidato == respostaCorreta) {
                System.out.println("Q" + (i + 1) + ": " + respostaCandidato + " : Correto");
            } else {
                System.out.println("Q" + (i + 1) + ": " + respostaCandidato + " : Errada, resposta correta (" + respostaCorreta + ")");
            }
        }

        scanner.close();
    }
}
