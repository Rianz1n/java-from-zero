package estudosjava.exercicios.exercicio;

import java.util.Scanner;

class Aluno {
    int idade;
    String nome;
    double nota;
}

public class Exercicio {

    public static void cadastrarAluno(Aluno a, Scanner ler) {
        System.out.print("Digite o nome do aluno: ");
        a.nome = ler.nextLine();
        System.out.print("Digite o nota do aluno: ");
        a.nota = ler.nextDouble();
        System.out.print("Digite a idade do aluno: ");
        a.idade = ler.nextInt();
    }

    public static void exibirAluno(Aluno a) {
        System.out.println("Nome: " + a.nome);
        System.out.println("Nota: " + a.nota);
        System.out.println("Idade: " + a.idade);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Aluno a = new Aluno();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("***Menu do aluno***");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Exibir aluno");
            System.out.println("3 - Sair");
            System.out.print("Digite uma opcao: ");
            opcao = ler.nextInt();
            ler.nextLine();

            if (opcao == 1) {
                cadastrarAluno(a, ler);
            }
            else if (opcao == 2) {
                exibirAluno(a);
            }
            else if (opcao == 3) {
                System.out.print("Saindo...");
            }
        }
        ler.close();
    }
}
