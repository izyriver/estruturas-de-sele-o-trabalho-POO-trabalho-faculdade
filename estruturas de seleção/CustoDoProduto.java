//15. Faça um Programa que tendo como dados de entrada o preço de custo de um produto e
//um código de origem, emita o preço junto de sua procedência. Caso o código não seja
//nenhum dos especificados, o produto deve ser classificado como importado. Código de
//origem: 1 - Sul, 2 - Norte 3 - Leste, 4 - Oeste, 5 ou 6 - nordeste 7 ou 8 Centro-oeste.

import java.util.Scanner;

public class CustoDoProduto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do preço de custo
        System.out.print("Digite o preço de custo do produto: ");
        double precoCusto = scanner.nextDouble();

        // Entrada do código de origem
        System.out.print("Digite o código de origem do produto: ");
        int codigoOrigem = scanner.nextInt();

        // Determinar procedência
        String procedencia;
        switch (codigoOrigem) {
            case 1:
                procedencia = "Sul";
                break;
            case 2:
                procedencia = "Norte";
                break;
            case 3:
                procedencia = "Leste";
                break;
            case 4:
                procedencia = "Oeste";
                break;
            case 5:
            case 6:
                procedencia = "Nordeste";
                break;
            case 7:
            case 8:
                procedencia = "Centro-Oeste";
                break;
            default:
                procedencia = "Importado";
                break;
        }

        // Exibir o resultado
        System.out.printf("Preço: R$ %.2f\nProcedência: %s\n", precoCusto, procedencia);

        scanner.close();
    }
}


