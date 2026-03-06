package estudosjava.exercicios.projetos;
import java.util.Scanner;

public class JogoForca {
    public static void main(String[] args) {        Scanner sc = new Scanner(System.in);

        String palavraSecreta = "CACHACEIRO"; // palavra que o jogador deve adivinhar
        char[] palavraOculta = new char[palavraSecreta.length()]; // array para esconder a palavra
        int tentativas = 6; // número máximo de erros permitidos
        boolean ganhou = false; // controla se o jogador venceu

        // Preenche o array com '_'
        for (int i = 0; i < palavraOculta.length; i++) {
            palavraOculta[i] = '_';
        }

        // Loop principal do jogo
        while (tentativas > 0 && !ganhou) { // mantem o loop enquanto o ganhou for falso !!

            System.out.println("\nPalavra: ");
            for (char c : palavraOculta) { //faz um char para cada letra da palavra oculta
                System.out.print(c + " "); // mostra letras ou _
            }

            System.out.println("\nTentativas restantes: " + tentativas);
            System.out.print("Digite uma letra: ");
            char letra = sc.next().toUpperCase().charAt(0); // lê uma letra e transforma em maiúscula

            boolean acertou = false; // controla se a letra existe na palavra

            // Verifica se a letra existe na palavra secreta
            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra) {
                    palavraOculta[i] = letra; // revela a letra correta
                    acertou = true;
                }
            }

            // Se não acertou, perde uma tentativa
            if (!acertou) {
                tentativas--;
                System.out.println("Errou!");
            } else {
                System.out.println("Acertou!");
            }

            // Verifica se o jogador ganhou
            ganhou = true;
            for (char c : palavraOculta) {
                if (c == '_') {
                    ganhou = false;
                    break;
                }
            }
        }

        // Resultado final
        if (ganhou) {
            System.out.println("\nParabéns! Você ganhou 🎉");
        } else {
            System.out.println("\nVocê perdeu 😢");
            System.out.println("A palavra era: " + palavraSecreta);
        }

        sc.close(); // fecha o Scanner

    }
}
