//32. O Hipermercado Tabajara está com uma promoção de carnes que é imperdível. Confira:
//Até 5 Kg Acima de 5 Kg
//File Duplo R$ 4,90 por Kg R$ 5,80 por Kg
//Alcatra R$ 5,90 por Kg R$ 6,80 por Kg
//Picanha R$ 6,90 por Kg R$ 7,80 por Kg

//Para atender a todos os clientes, cada cliente poderá levar apenas um dos tipos
//de carne da promoção, porém não há limites para a quantidade de carne por
//cliente. Se compra for feita no cartão Tabajara o cliente receberá ainda um
//desconto de 5% sobre o total a compra. Escreva um programa que peça o tipo e
//a quantidade de carne comprada pelo usuário e gere um cupom fiscal, contendo
//as informações da compra: tipo e quantidade de carne, preço total, tipo de
//pagamento, valor do desconto e valor a pagar.


import java.util.Scanner;

public class Hipermercado {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        // Opções de carne
        System.out.println("Escolha o tipo de carne:");
        System.out.println("1 - Filé Duplo");
        System.out.println("2 - Alcatra");
        System.out.println("3 - Picanha");
        System.out.print("Digite a opção (1-3): ");
        int tipo = Scanner.nextInt();

        // Quantidade
        System.out.print("Digite a quantidade (em Kg): ");
        double quantidade = Scanner.nextDouble();

        // Tipo de carne e preço por Kg
        String tipoCarne = "";
        double precoKg = 0;

        switch (tipo) {
            case 1:
                tipoCarne = "Filé Duplo";
                precoKg = (quantidade <= 5) ? 4.90 : 5.80;
                break;
            case 2:
                tipoCarne = "Alcatra";
                precoKg = (quantidade <= 5) ? 5.90 : 6.80;
                break;
            case 3:
                tipoCarne = "Picanha";
                precoKg = (quantidade <= 5) ? 6.90 : 7.80;
                break;
            default:
                System.out.println("Opção inválida!");
                Scanner.close();
                return;
        }

        // Pagamento
        System.out.print("Pagamento com Cartão Tabajara? (s/n): ");
        char cartao = Scanner.next().toLowerCase().charAt(0);
        boolean comCartao = (cartao == 's');

        // Cálculos
        double total = quantidade * precoKg;
        double desconto = comCartao ? total * 0.05 : 0;
        double valorFinal = total - desconto;

        // Cupom Fiscal
    
        System.out.printf("Tipo de carne:", tipoCarne);
        System.out.printf("Quantidade:", quantidade);
        System.out.printf("Preço total:", total);
        System.out.printf("Tipo de pagamento:", comCartao ? "Cartão Tabajara" : "Outro");
        System.out.printf("Valor do desconto:", desconto);
        System.out.printf("Valor a pagar:", valorFinal);
        System.out.println("------------------------");

        Scanner.close();
    }
}
