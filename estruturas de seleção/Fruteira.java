//31. Uma fruteira está vendendo frutas com a seguinte tabela de preços:
//Até 5 Kg Acima de 5 Kg
//Morango R$ 2,50 por Kg R$ 2,20 por Kg
//Maçã R$ 1,80 por Kg R$ 1,50 por Kg

//Se o cliente comprar mais de 8 Kg em frutas ou o valor total da compra
//ultrapassar R$ 25,00, receberá ainda um desconto de 10% sobre este total.
//Escreva um algoritmo para ler a quantidade (em Kg) de morangos e a
//quantidade (em Kg) de maças adquiridas e escreva o valor a ser pago pelo
//cliente.

import java.util.Scanner;

public class Fruteira {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a quantidade de morangos (kg): ");
        double kgMorango = scanner.nextDouble();

        System.out.print("Digite a quantidade de maçãs (kg): ");
        double kgMaca = scanner.nextDouble();

        // Preço por Kg
        double precoMorango = (kgMorango <= 5) ? 2.50 : 2.20;
        double precoMaca = (kgMaca <= 5) ? 1.80 : 1.50;

        // Cálculo dos totais
        double totalMorango = kgMorango * precoMorango;
        double totalMaca = kgMaca * precoMaca;
        double total = totalMorango + totalMaca;

        // Verificação de desconto
        if ((kgMorango + kgMaca > 8) || total > 25.00) {
            total = total * 0.90; // Aplica 10% de desconto
        }

        // Saída
        System.out.printf("Valor a pagar: R$ %.2f%n", total);

        scanner.close();
    }
}
