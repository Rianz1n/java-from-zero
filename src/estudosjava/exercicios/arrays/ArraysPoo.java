package estudosjava.exercicios.arrays;

import java.util.Scanner;
import estudosjava.exercicios.classes.Produtos;

public class ArraysPoo {

    // valida nome
    static boolean validarNome(Produtos[] cadastrar, int i){
        if ((cadastrar[i].nome == null || cadastrar[i].nome.trim().isEmpty())
                || cadastrar[i].nome.matches(".*\\d.*")){
            System.out.println("Nome inválido! Digite novamente:");
            return false;
        }
        return true;
    }

    // valida quantidade (>0)
    static boolean validarQuantidade(Produtos[] cadastrar, int i){
        if (cadastrar[i].quantidade <= 0){
            System.out.println("Quantidade inválida! Digite novamente:");
            return false;
        }
        return true;
    }

    // valida preço (>0)
    static boolean validarPreco(Produtos[] cadastrar, int i){
        if (cadastrar[i].preco <= 0){
            System.out.println("Preço inválido! Digite novamente:");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Produtos[] cadastrar = new Produtos[5]; // criando array e definindo que ele guarda 5 produtos

        for(int i = 0; i < cadastrar.length; i++){

            cadastrar[i] = new Produtos();

            // NOME
            System.out.print("Digite o nome do produto " + (i+1) + ": ");
            cadastrar[i].nome = input.nextLine();

            while(!validarNome(cadastrar, i)){
                cadastrar[i].nome = input.nextLine();
            }

            // QUANTIDADE (impede string)
            System.out.print("Digite a quantidade do produto: ");
            while(!input.hasNextInt()){
                System.out.println("Entrada inválida! Digite apenas números.");
                input.next();
            }
            cadastrar[i].quantidade = input.nextInt();

            while(!validarQuantidade(cadastrar, i)){
                while(!input.hasNextInt()){
                    System.out.println("Entrada inválida! Digite apenas números.");
                    input.next();
                }
                cadastrar[i].quantidade = input.nextInt();
            }

            // PREÇO (impede string)
            System.out.print("Digite o valor do produto: ");
            while(!input.hasNextDouble()){
                System.out.println("Entrada inválida! Digite apenas números.");
                input.next();
            }
            cadastrar[i].preco = input.nextDouble();

            while(!validarPreco(cadastrar, i)){
                while(!input.hasNextDouble()){
                    System.out.println("Entrada inválida! Digite apenas números.");
                    input.next();
                }
                cadastrar[i].preco = input.nextDouble();
            }

            input.nextLine(); // limpar ENTER
        }

        // MOSTRAR PRODUTOS
        System.out.println("\nMENU DE PRODUTOS");

        for(int i = 0; i < cadastrar.length; i++){
            System.out.println("********************");
            System.out.println("Produto " + (i+1));
            System.out.println("Nome: " + cadastrar[i].nome);
            System.out.println("Quantidade: " + cadastrar[i].quantidade);
            System.out.println("Preço: " + cadastrar[i].preco);
        }

        input.close();
    }
}
