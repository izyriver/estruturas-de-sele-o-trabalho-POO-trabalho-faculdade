//18.Faça um Programa que peça os 3 lados de um triângulo. O programa deverá informar se
//os valores podem ser um triângulo. Indique, caso os lados formem um triângulo, se o mesmo
//é: equilátero, isósceles ou escaleno.
//Dicas:
//Três lados formam um triângulo quando a soma de quaisquer dois lados for maior que o
//terceiro;
//Triângulo Equilátero: três lados iguais;
//Triângulo Isósceles: quaisquer dois lados iguais;
//Triângulo Escaleno: três lados diferentes;

import java.util.Scanner;

public class LadosDoTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita os lados do triângulo
        System.out.print("Digite o primeiro lado do triângulo: ");
        double lado1 = scanner.nextDouble();

        System.out.print("Digite o segundo lado do triângulo: ");
        double lado2 = scanner.nextDouble();

        System.out.print("Digite o terceiro lado do triângulo: ");
        double lado3 = scanner.nextDouble();

        // Verifica se os lados formam um triângulo
        if ((lado1 + lado2 > lado3) && 
            (lado1 + lado3 > lado2) && 
            (lado2 + lado3 > lado1)) {

            System.out.println("Os lados formam um triângulo.");

            // Verifica o tipo de triângulo
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("Tipo: Triângulo Equilátero.");
            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                System.out.println("Tipo: Triângulo Isósceles.");
            } else {
                System.out.println("Tipo: Triângulo Escaleno.");
            }

        } else {
            System.out.println("Os lados NÃO formam um triângulo.");
        }

        scanner.close();
    }
}
