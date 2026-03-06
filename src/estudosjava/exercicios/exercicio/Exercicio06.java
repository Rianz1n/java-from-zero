package estudosjava.exercicios.exercicio;

import estudosjava.exercicios.classes.Funcionario;
import java.util.Scanner;

public class Exercicio06 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Funcionario[] funcionarios = new Funcionario[2];


        for (int i = 0; i < funcionarios.length; i++) {
            System.out.println("Funcionario " + (i + 1));
            funcionarios[i] = new Funcionario();
            funcionarios[i].cadastrar(input);
        }


        System.out.println("\n*** FUNCIONARIOS CADASTRADOS ***\n");

        for (int i = 0; i < funcionarios.length; i++) {
            funcionarios[i].imprimir();
        }


        Funcionario maiorSalario = funcionarios[0];

        for (int i = 1; i < funcionarios.length; i++) {
            if (funcionarios[i].getSalario() > maiorSalario.getSalario()) {
                maiorSalario = funcionarios[i];
            }
        }

        System.out.println("FUNCIONARIO COM MAIOR SALARIO:");
        maiorSalario.imprimir();

        // calcular média salario
        double soma = 0;

        for (int i = 0; i < funcionarios.length; i++) {
            soma += funcionarios[i].getSalario();
        }

        double media = soma / funcionarios.length;

        System.out.println("MEDIA SALARIAL: " + media);

        input.close();
    }
}