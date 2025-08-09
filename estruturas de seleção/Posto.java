//30. Um posto está vendendo combustíveis com a seguinte tabela de descontos:
//Álcool:
//até 20 litros, desconto de 3% por litro 
//acima de 20 litros, desconto de 5% por litro
//Gasolina:
//até 20 litros, desconto de 4% por litro
//acima de 20 litros, desconto de 6% por litro
//Escreva um algoritmo que leia o número de litros vendidos, o tipo de combustível (codificado
//da seguinte forma: A-álcool, G-gasolina), calcule e imprima o valor a ser pago pelo cliente
//sabendo-se que o preço do litro da gasolina é R$ 2,50 o preço do litro do álcool é R$ 1,90.

import java.util.Scanner;

public class Posto {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Preços por litro
        final double PRECO_ALCOOL = 1.90;
        final double PRECO_GASOLINA = 2.50;

        // Entrada de dados
        System.out.print("Digite o número de litros vendidos: ");
        double litros = input.nextDouble();

        System.out.print("Digite o tipo de combustível (A - Álcool, G - Gasolina): ");
        char tipo = input.next().toUpperCase().charAt(0);

        double precoLitro = 0;
        double descontoPorcentagem = 0;

        // Determinação do preço e desconto
        if (tipo == 'A') {
            precoLitro = PRECO_ALCOOL;
            if (litros <= 20) {
                descontoPorcentagem = 3;
            } else {
                descontoPorcentagem = 5;
            }
        } else if (tipo == 'G') {
            precoLitro = PRECO_GASOLINA;
            if (litros <= 20) {
                descontoPorcentagem = 4;
            } else {
                descontoPorcentagem = 6;
            }
        } else {
            System.out.println("Tipo de combustível inválido.");
            input.close();
            return;
        }

        // Cálculo do valor total com desconto
        double valorBruto = precoLitro * litros;
        double desconto = valorBruto * (descontoPorcentagem / 100);
        double valorFinal = valorBruto - desconto;

        // Saída
        System.out.printf("Valor a ser pago: R$ %.2f\n", valorFinal);

        input.close();
    }
}
