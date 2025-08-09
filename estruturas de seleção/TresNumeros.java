//10.Faça um Programa que leia três números e mostre o maior e o menor deles.

import java.util.Scanner;

public class TresNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura dos três números
        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        System.out.print("Digite o terceiro número: ");
        int num3 = scanner.nextInt();

        // Inicializa maior e menor com o primeiro número
        int maior = num1;
        int menor = num1;

        // Verifica o maior
        if (num2 > maior) {
            maior = num2;
        }
        if (num3 > maior) {
            maior = num3;
        }

        // Verifica o menor
        if (num2 < menor) {
            menor = num2;
        }
        if (num3 < menor) {
            menor = num3;
        }

        // Exibe os resultados
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);

        scanner.close();
    }
}
