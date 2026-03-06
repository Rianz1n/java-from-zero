package estudosjava.exercicios.exercicio;

import estudosjava.exercicios.classes.Ex04;
import java.util.Scanner;

public class Exercicio04 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Ex04[] celulares = new Ex04[3];

        celulares[0] = new Ex04("Iphone 11", 1600, 5);
        celulares[1] = new Ex04("Iphone 12", 2200, 3);
        celulares[2] = new Ex04("Iphone 13", 3000, 2);

        Ex04 carrinho = null;

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n===== MENU DE CELULARES =====");
            System.out.println("1 - Mostrar celulares disponíveis");
            System.out.println("2 - Ver carrinho");
            System.out.println("3 - Consultar valor das parcelas");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = input.nextInt();

            switch (opcao) {

                case 1:
                    for (int i = 0; i < celulares.length; i++) {
                        System.out.println("Código: " + i);
                        celulares[i].mostrarAparelho();
                    }

                    System.out.print("Digite o código do celular: ");
                    int escolha = input.nextInt();

                    if (escolha >= 0 && escolha < celulares.length) {

                        if (celulares[escolha].getQuantidade() > 0) {
                            carrinho = celulares[escolha];

                            // diminui estoque
                            celulares[escolha].setQuantidade(
                                    celulares[escolha].getQuantidade() - 1
                            );

                            System.out.println("Produto adicionado ao carrinho!");
                        } else {
                            System.out.println("Produto sem estoque!");
                        }

                    } else {
                        System.out.println("Código inválido!");
                    }

                    break;

                case 2:
                    if (carrinho != null) {
                        System.out.println("\nProduto no carrinho:");
                        carrinho.mostrarAparelho();
                    } else {
                        System.out.println("Carrinho vazio!");
                    }
                    break;

                case 3:
                    if (carrinho != null) {

                        System.out.print("Em quantas parcelas? ");
                        int parcelas = input.nextInt();

                        double valorParcela = carrinho.getPreco() / parcelas;

                        System.out.println("Valor de cada parcela: R$ " + valorParcela);

                    } else {
                        System.out.println("Carrinho vazio!");
                    }
                    break;

                case 4:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        input.close();
    }
}