package estudosjava.exercicios.exercicio;
import estudosjava.exercicios.classes.Apartamento;

import java.util.Scanner;

public class CadastroApartamento {

    public static void calcularMedia(Apartamento[] apartamentos){
        double media = 0;

        for(int i = 0; i < apartamentos.length; i++){
            media += apartamentos[i].valorAluguel;
        }
        media /= apartamentos.length;

        System.out.println(media);

    }

    public static void main(String[] args) {
        Apartamento [] apartamentos = new Apartamento[2];
        Scanner input = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("===MENU APARTAMENTOS===");
            System.out.println("1 - Cadastrar Apartamento");
            System.out.println("2 - Listar Todos");
            System.out.println("3 - Mostrar apenas disponiveis");
            System.out.println("4 - Calcular média dos aluguéis");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = input.nextInt();

            if (opcao == 1) {
                for(int i = 0; i < apartamentos.length; i++){
                    apartamentos[i] = new Apartamento();
                    apartamentos[i].cadastrar(input, i);
                }
            }
            else if (opcao == 2) {
                for(int i = 0; i < apartamentos.length; i++){
                    apartamentos[i].mostrarDados();
                }
            }
            else if (opcao == 3) {
                for(int i = 0; i < apartamentos.length; i++){
                    if (!apartamentos[i].alugado) { // ele testa se apartamento alugado e falso , se for falso mostra os apartamentos disponiveis.
                        apartamentos[i].mostrarDados();
                    }
                    else {
                        System.out.println("Nao tem nenhum apartamento disponivel no momento!");
                    }
                }
            }
            else if (opcao == 4) {
                calcularMedia(apartamentos);
            }
            else{
                System.out.print("Digite um valor valido!");
            }

        }
        input.close();
    }
}
