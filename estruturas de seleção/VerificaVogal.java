//5. Faça um Programa que verifique se uma letra digitada é vogal.

import java.util.Scanner;

public class VerificaVogal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma letra: ");
        String input = scanner.nextLine();

        // Verifica se o usuário digitou exatamente 1 caractere
        if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
            System.out.println("Entrada inválida. Por favor, digite apenas uma letra.");
        } else {
            char letra = Character.toLowerCase(input.charAt(0));

            // Verifica se é uma vogal
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                System.out.println("A letra digitada é uma vogal.");
            } else {
                System.out.println("A letra digitada não é uma vogal.");
            }
        }

        scanner.close();
    }
}
