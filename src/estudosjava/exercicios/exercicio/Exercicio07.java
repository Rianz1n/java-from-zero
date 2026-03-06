package estudosjava.exercicios.exercicio;
import estudosjava.exercicios.classes.Colaboradores;

import java.util.ArrayList;
import java.util.Scanner;
public class Exercicio07 {
    public static void main(String[] args) {
        ArrayList<Colaboradores> colaboradores1 = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("1- Adicionar colaboradores");
            System.out.println("2- Listar colaboradores");
            System.out.println("3- Aumentar salario");
            System.out.println("4- Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = input.nextInt();

            if (opcao == 1) {
                System.out.print("Digite a quantidade de colaboradores que deseja adicionar :");
                int quantidade = input.nextInt();

                for (int i = 0; i < quantidade; i++) {
                    Colaboradores colaboradores = new Colaboradores();
                    colaboradores.adicionarColaboradores(input, quantidade, i);
                    colaboradores1.add(colaboradores);
                }

            }
            if (opcao == 2) {
                for (Colaboradores colaboradores : colaboradores1) {
                    colaboradores.imprimir();
                }
            }
            if (opcao == 3) {
                input.nextLine(); // limpar buffer

                System.out.print("Digite o nome do colaborador: ");
                String nomeBusca = input.nextLine();

                for (Colaboradores colaboradores : colaboradores1) {

                    if (colaboradores.getNome().equalsIgnoreCase(nomeBusca)) {

                        System.out.print("Digite o valor do aumento: ");
                        double aumento = input.nextDouble();

                        double novoSalario = colaboradores.getSalario() + aumento;

                        colaboradores.setSalario(novoSalario);

                        System.out.println("Salario atualizado com sucesso!");
                    }
                }
            }
            if (opcao == 4) {
                break;
            }
        }
        input.close();
    }
}