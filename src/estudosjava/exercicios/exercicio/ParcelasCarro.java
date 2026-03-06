package estudosjava.exercicios.exercicio;

import java.util.Scanner;

public class ParcelasCarro {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite o valor do carro: ");
        float valorCarro = input.nextFloat();

        for (int parcela = 1; parcela <= 60; parcela++) {
            float valorParcela = valorCarro / parcela;  // Divide o valor do carro pelas parcelas e guarda em valorParcela

            if (valorParcela >= 100 &&  valorParcela <= 1000000) {
                System.out.println("Parcela: " + parcela + "x = R$ " + valorParcela);
            } else {
                break;
            }
        }

        input.close();
    }
}
