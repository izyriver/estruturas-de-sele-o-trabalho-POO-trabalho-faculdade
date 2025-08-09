//3. Faça um Programa que verifique se uma letra digitada é "F" ou "M". Conforme a letra
//escrever: F - Feminino, M - Masculino.

import java.util.Scanner;

public class genero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma letra (F ou M): ");
        String letra = scanner.nextLine().trim().toUpperCase(); // remove espaços e converte para maiúscula

        if (letra.equals("F")) {
            System.out.println("F - Feminino");
        } else if (letra.equals("M")) {
            System.out.println("M - Masculino");
        } else {
            System.out.println("Letra inválida. Por favor, digite F ou M.");
        }

        scanner.close();
    }
}
