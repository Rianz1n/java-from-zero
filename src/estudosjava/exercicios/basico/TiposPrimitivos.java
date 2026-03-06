package estudosjava.exercicios.basico; // Define o pacote onde essa classe está organizada
import java.util.Scanner; // Importa a classe Scanner para ler dados digitados pelo usuário

// TiposPrimitivos.java: Int , Float , Double , Char , Boolean , Byte , Short , Long.
public class TiposPrimitivos { // Cria a classe do programa (o nome do arquivo deve ser TiposPrimitivos.java)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);   // Cria o Scanner para ler o que o usuário digitar no teclado
        System.out.print("Digite um numero: "); // Mostra uma mensagem pedindo para o usuário digitar um número

        int numero = input.nextInt(); // Lê o número digitado e guarda na variável "numero"

        for (int tabuada = 1; tabuada <= 10; tabuada++) { // Loop for que começa em 1 e vai até 10
            System.out.println(tabuada + " X " + numero + " = " + (tabuada * numero)); // Mostra o cálculo da tabuada na tela
        }
        input.close();
        // Fecha o Scanner (boa prática para liberar memória)
    }
}
