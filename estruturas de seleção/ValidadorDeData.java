//21. Faça um Programa que peça uma data no formato dd/mm/aaaa e determine se a mesma
//é uma data válida.

import java.util.Scanner;

public class ValidadorDeData {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite uma data no formato dd/mm/aaaa: ");
        String data = scanner.nextLine();
        
        if (dataValida(data)) {
            System.out.println("A data é válida.");
        } else {
            System.out.println("A data é inválida.");
        }
        
        scanner.close();
    }

    public static boolean dataValida(String data) {
        if (data == null || !data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return false;
        }

        String[] partes = data.split("/");
        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int ano = Integer.parseInt(partes[2]);

        // Verifica se mês está entre 1 e 12
        if (mes < 1 || mes > 12) {
            return false;
        }

        // Dias máximos por mês
        int[] diasPorMes = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        // Verifica ano bissexto
        if (mes == 2 && ehAnoBissexto(ano)) {
            diasPorMes[1] = 29;
        }

        // Verifica se dia é válido para o mês
        return dia >= 1 && dia <= diasPorMes[mes - 1];
    }

    public static boolean ehAnoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }
}
