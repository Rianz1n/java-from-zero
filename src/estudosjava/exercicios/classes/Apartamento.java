package estudosjava.exercicios.classes;

import estudosjava.exercicios.exercicio.CadastroApartamento;

import java.util.Scanner;

public class Apartamento {
    public int numero;
    public int andar;
    public double valorAluguel;
    public boolean alugado;

    public void mostrarDados(){
        System.out.println("Numero do apartamento: " + this.numero);
        System.out.println("Andar do apartamento: " + this.andar);
        System.out.println("Valor do apartamento: " + this.valorAluguel);
        if(this.alugado){
            System.out.println("Alugado!!");
        }
    }
    public void cadastrar(Scanner input, int i){
            System.out.print("Digite o numero do apartamento " + (i+ 1) + ": ");
            this.numero = input.nextInt();
            System.out.print("Digite o andar do apartamento " + ": ");
            this.andar = input.nextInt();
            System.out.print("Digite o valor do aluguel do apartamento " + ": ");
            this.valorAluguel = input.nextDouble();
            System.out.println("**************************");

    }

}

