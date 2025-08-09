//22. Faça um Programa que leia um número inteiro menor que 1000 e imprima a quantidade
//de centenas, dezenas e unidades do mesmo.
//Exemplo:
//326 = 3 centenas, 2 dezenas e 6 unidades
//12 = 1 dezena e 2 unidades Testar com: 326, 300, 100, 320, 310,305, 301, 101, 311, 111, 25,
//20, 10, 21, 11, 1, 7 e 16

import java.util.Scanner;

public class MenorQue100 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro menor que 1000: ");
        int numero = scanner.nextInt();

        if (numero >= 1000 || numero < 0) {
            System.out.println("Número inválido! Deve ser entre 0 e 999.");
        } else {
            int centenas = numero / 100;
            int dezenas = (numero % 100) / 10;
            int unidades = numero % 10;

            StringBuilder resultado = new StringBuilder();

            if (centenas > 0) {
                resultado.append(centenas)
                        .append(centenas == 1 ? " centena" : " centenas");
            }

            if (dezenas > 0) {
                if (resultado.length() > 0) resultado.append(", ");
                resultado.append(dezenas)
                        .append(dezenas == 1 ? " dezena" : " dezenas");
            }

            if (unidades > 0) {
                if (resultado.length() > 0) resultado.append(" e ");
                resultado.append(unidades)
                        .append(unidades == 1 ? " unidade" : " unidades");
            }

            if (numero == 0) {
                resultado.append("0 unidades");
            }

            System.out.println(numero + " = " + resultado.toString());
        }

        scanner.close();
    }
}
