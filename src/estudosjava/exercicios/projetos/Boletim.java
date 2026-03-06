package estudosjava.exercicios.projetos;

import java.util.Scanner;
import estudosjava.exercicios.classes.Alunos;

public class Boletim {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Alunos aluno = new Alunos();

        System.out.print("Digite o nome: ");
        aluno.setNome(sc.nextLine());

        double soma = 0;

        // Digitar 3 notas
        for (int i = 0; i < 3; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            double nota = sc.nextDouble();

            aluno.getNotas()[i] = nota; // guarda no array
            soma += nota; // soma as notas
        }

        double media = soma / 3;
        aluno.setMedia(media);

        // Definir situação
        if (media >= 7) {
            aluno.setSituacao("Aprovado");
        } else if (media >= 5) {
            aluno.setSituacao("Recuperação");
        } else {
            aluno.setSituacao("Reprovado");
        }

        // Mostrar resultado
        System.out.println("\n===== BOLETIM =====");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Média: " + aluno.getMedia());
        System.out.println("Situação: " + aluno.getSituacao());

        sc.close();
    }
}