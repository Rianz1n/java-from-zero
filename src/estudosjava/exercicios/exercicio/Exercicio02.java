package estudosjava.exercicios.exercicio;
import java.util.Scanner;

class Carro{
    public String nome;
    public String marca;
    public String modelo;
    public String cor;
}
public class Exercicio02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Carro [] carro = new Carro[2];

        carro[0] = new Carro();
        carro[1] = new Carro();

        for (int i =0; i < carro.length; i++){
            System.out.print("Digite o nome do carro " + (i+1) + ": ");
            carro[i].nome = input.nextLine();

            System.out.print("Digite a marca do carro"  + ": ");
            carro[i].marca = input.nextLine();

            System.out.print("Digite a modelo do carro"  + ": ");
            carro[i].modelo = input.nextLine();

            System.out.print("Digite a cor do carro"  + ": ");
            carro[i].cor = input.nextLine();
            System.out.println("*******************************");
        }

        for (int i =0; i < carro.length; i++){
            System.out.println("MENU DO CARRO " + (i+1) + ":");
            System.out.println("Carro" + (i+1) + " : " + carro[i].nome);
            System.out.println("Carro" + ": " + carro[i].marca);
            System.out.println("Carro" + ": " + carro[i].modelo);
            System.out.println("Carro" + ": " + carro[i].cor);
            System.out.println("*******************************");
        }

        input.close();
    }
}
