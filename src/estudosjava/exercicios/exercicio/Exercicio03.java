package estudosjava.exercicios.exercicio;
import java.util.Scanner;

// Classe que representa um aluno
class Membros {
    String nome;
    int idade;
    char sexo;
}

public class Exercicio03 {

    // Método para cadastrar alunos
    public static void cadastrarAlunos(Membros[] membros, Scanner input) {

        for (int i = 0; i < membros.length; i++) {

            // Criando o objeto dentro do array
            membros[i] = new Membros();

            System.out.print("Digite o nome do aluno " + (i + 1) + ":");
            membros[i].nome = input.nextLine();

            System.out.print("Digite a idade do aluno:");
            membros[i].idade = input.nextInt();

            System.out.print("Digite o sexo do aluno:");
            membros[i].sexo = input.next().charAt(0);

            input.nextLine(); // limpar ENTER

            System.out.println("Aluno cadastrado com sucesso!\n");
        }
    }

    // Método para mostrar alunos
    public static void mostrarAlunos(Membros[] membros) {

        for (int i = 0; i < membros.length; i++) {

            if (membros[i] != null) {
                System.out.println("Nome: " + membros[i].nome);
                System.out.println("Idade: " + membros[i].idade);
                System.out.println("Sexo: " + membros[i].sexo);
                System.out.println("-------------------");
            } else {
                System.out.println("Aluno ainda não cadastrado.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Membros[] membros = new Membros[3];

        int opcao;

        do {
            System.out.println("=== MENU ===");
            System.out.println("1 - Cadastrar Alunos");
            System.out.println("2 - Mostrar Alunos");
            System.out.println("3 - Sair");
            System.out.print("Digite opcao: ");
            opcao = input.nextInt();
            input.nextLine(); // limpar ENTER

            if (opcao == 1) {
                cadastrarAlunos(membros, input);
            }
            else if (opcao == 2) {
                mostrarAlunos(membros);
            }

        } while (opcao != 3);

        System.out.println("Programa finalizado!");
    }
}
