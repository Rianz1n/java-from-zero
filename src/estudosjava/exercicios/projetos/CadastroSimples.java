package estudosjava.exercicios.projetos;
import java.util.Scanner;

// Classe Aluno (POO básica)
class Garoto {
    String nome;
    int idade;
    double nota;
}

public class CadastroSimples {
    public static void main(String[] args){
        Garoto[]  garoto = new Garoto[3];

        Scanner input = new Scanner(System.in);

        for (int i = 0; i < garoto.length; i++){ // Enquanto a quantidade de aluno for 0 ele incrementa mais 1 aluno
            garoto[i] = new Garoto(); // agora arrays alunos , recebe a informacao da classe objeto Aluno.
            System.out.println("Aluno " + (i+1) );
            System.out.print("Digite o nome do aluno: ");
            garoto[i].nome = input.nextLine(); // Le string

            System.out.print("Digite a idade : ");
            garoto[i].idade = input.nextInt(); // Le int

            System.out.print("Digite a nota : ");
            garoto[i].nota = input.nextDouble(); // Le Double
            input.nextLine();
        }

        System.out.println("***ALUNOS CADASTRADOS***");
        for (int i = 0; i < garoto.length; i++){
            System.out.println(garoto[i].nome);
            System.out.println(garoto[i].idade);
            System.out.println(garoto[i].nota);
        }
        input.close();
    }
}