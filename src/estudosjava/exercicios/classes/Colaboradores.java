package estudosjava.exercicios.classes;
import java.util.ArrayList;
import java.util.Scanner;

public class Colaboradores {
    private String nome;
    private int idade;
    private double salario;

    public Colaboradores(String nome, int idade, double salario) {
        this.nome = nome;
        this.idade = idade;
        this.salario = salario;
    }

    public Colaboradores() {}

    public void adicionarColaboradores(Scanner input, int quantidade, int i){
            System.out.print("Digite o nome do colaborador " + (i+1) + " :");
            input.nextLine();
            nome = input.nextLine();

            System.out.print("Digite a idade do colaborador :");
            idade = input.nextInt();

            System.out.print("Digite o salario do colaborador :");
            salario = input.nextDouble();
            while (salario <= 0){
                System.out.println("Digite um salario valido!!");
                System.out.print("Digite o salario :");
                salario = input.nextDouble();
            }
    }

    public void imprimir(){
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salario: " + salario);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
