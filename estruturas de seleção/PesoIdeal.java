//9. Tendo como dado de entrada a altura, peso e sexo, construa um algoritmo que calcule
//o peso ideal, utilizando as seguintes fórmulas:
//Para homens: (72.7*h) - 58
//Para mulheres: (62.1*h) - 44.7
//(h = altura)
//Ao final o algoritmo deve mostrar:
//- Altura, peso e sexo;
//- Peso Ideal;
//- Mensagem se está acima, abaixo ou no peso ideal;

import java.util.Scanner;

public class PesoIdeal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a altura (em metros): ");
        double altura = input.nextDouble();

        System.out.print("Digite o peso atual (em kg): ");
        double peso = input.nextDouble();

        System.out.print("Digite o sexo (M para masculino / F para feminino): ");
        char sexo = input.next().toUpperCase().charAt(0);

        double pesoIdeal;

        // Cálculo do peso ideal com base no sexo
        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido. Use 'M' para masculino ou 'F' para feminino.");
            input.close();
            return;
        }

        // Exibição dos dados
        System.out.printf("\nAltura: %.2f m\n", altura);
        System.out.printf("Peso: %.2f kg\n", peso);
        System.out.println("Sexo: " + (sexo == 'M' ? "Masculino" : "Feminino"));
        System.out.printf("Peso ideal: %.2f kg\n", pesoIdeal);

        // Comparação com o peso ideal
        if (peso > pesoIdeal) {
            System.out.println("Você está acima do peso ideal.");
        } else if (peso < pesoIdeal) {
            System.out.println("Você está abaixo do peso ideal.");
        } else {
            System.out.println("Você está no peso ideal.");
        }

        input.close();
    }
}
