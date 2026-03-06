package estudosjava.exercicios.exercicio;

import estudosjava.exercicios.classes.Informacoes;
import java.util.Scanner;

public class Exercicio05 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Informacoes informacoes = new Informacoes();

        System.out.println("=== CADASTRO DE PRODUTO ===");

        System.out.print("Digite o nome do produto: ");
        informacoes.setNome(input.nextLine());

        System.out.print("Digite o preco do produto: ");
        informacoes.setPreco(input.nextDouble());

        System.out.print("Digite a quantidade do produto: ");
        informacoes.setQuantidade(input.nextInt());

        System.out.println();
        informacoes.imprimirProdutos();

        input.close();
    }
}