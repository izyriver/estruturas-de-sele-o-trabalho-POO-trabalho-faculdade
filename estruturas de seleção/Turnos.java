//11.Faça um Programa que pergunte em que turno você estuda. Peça para digitar M-
//Matutino ou V-Vespertino ou N- Noturno. Imprima a mensagem "Bom Dia!", "Boa

//Tarde!" ou "Boa Noite!" , conforme o caso.

import java.util.Scanner;

public class Turnos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o turno do usuário
        System.out.print("Em que turno você estuda? (M - Matutino, V - Vespertino, N - Noturno): ");
        String turno = scanner.nextLine().toUpperCase(); // Converte para maiúsculo para facilitar a comparação

        // Verifica e imprime a mensagem apropriada
        switch (turno) {
            case "M":
                System.out.println("Bom Dia!");
                break;
            case "V":
                System.out.println("Boa Tarde!");
                break;
            case "N":
                System.out.println("Boa Noite!");
                break;
            default:
                System.out.println("Turno inválido. Por favor, digite M, V ou N.");
        }

        scanner.close();
    }
}
