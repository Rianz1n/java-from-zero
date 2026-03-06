package estudosjava.exercicios.associacao;

import estudosjava.exercicios.classes.Jogador;

public class Jogador_Test {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("Leandrinho");
        Jogador jogador2 = new Jogador("Rian");
        Jogador jogador3 = new Jogador("Tiger");
        Jogador [] jogadores = {jogador1, jogador2, jogador3};

        for(int i = 0; i < jogadores.length; i++){
            System.out.println(jogadores[i].getNome());
        }

    }
}
