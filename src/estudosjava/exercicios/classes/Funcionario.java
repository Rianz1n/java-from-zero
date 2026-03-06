package estudosjava.exercicios.classes;

import java.util.Scanner;

public class Funcionario {

    private String nome;
    private int idade;
    private double salario;


    public void cadastrar(Scanner input) {
        System.out.print("Digite o nome do funcionario: ");
        this.nome = input.nextLine();

        System.out.print("Digite a idade: ");
        this.idade = input.nextInt();

        System.out.print("Digite o salario: ");
        this.salario = input.nextDouble();

        input.nextLine(); // limpa o enter
        System.out.println();
    }


    public void imprimir() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Salario: " + this.salario);
        System.out.println("------------------------");
    }

    // Getter do salario (usado para comparar)
    public double getSalario() {
        return salario;
    }
}