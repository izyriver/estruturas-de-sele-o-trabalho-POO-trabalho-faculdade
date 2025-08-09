//29. Faça um programa que faça 5 perguntas para uma pessoa sobre um crime. As perguntas
//são:
//"Telefonou para a vítima?"
//"Esteve no local do crime?"
//"Mora perto da vítima?"
//"Devia para a vítima?"
//"Já trabalhou com a vítima?"
//O programa deve no final emitir uma classificação sobre a participação da pessoa no crime.
//Se a pessoa responder positivamente a 2 questões ela deve ser classificada como "Suspeita",
//entre 3 e 4 como "Cúmplice" e 5 como "Assassino". Caso contrário, ele será classificado como
//"Inocente".

import java.util.Scanner;

public class Crime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String[] perguntas = {
            "Telefonou para a vítima?",
            "Esteve no local do crime?",
            "Mora perto da vítima?",
            "Devia para a vítima?",
            "Já trabalhou com a vítima?"
        };

        int respostasPositivas = 0;

        System.out.println("Responda com 'sim' ou 'não' às perguntas a seguir:\n");

        for (String pergunta : perguntas) {
            System.out.print(pergunta + " ");
            String resposta = scanner.nextLine().trim().toLowerCase();

            if (resposta.equals("sim")) {
                respostasPositivas++;
            }
        }

        // Classificação baseada nas respostas positivas
        System.out.println("\nClassificação:");
        if (respostasPositivas == 5) {
            System.out.println("Assassino");
        } else if (respostasPositivas >= 3) {
            System.out.println("Cúmplice");
        } else if (respostasPositivas == 2) {
            System.out.println("Suspeita");
        } else {
            System.out.println("Inocente");
        }

        scanner.close();
    }
}
