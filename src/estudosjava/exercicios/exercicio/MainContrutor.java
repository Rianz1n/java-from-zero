package estudosjava.exercicios.exercicio;

import estudosjava.exercicios.classes.Construtores;

public class MainContrutor {
    public static void main(String[] args) {
        Construtores contrutores = new Construtores("Rian",25,3);

        contrutores.imprimir();
        contrutores.setIdade(15); //troquei o valor de idade usando o set
        if (contrutores.getAltura() > 2) {
            System.out.println("Altura maior que 2!");
        }
        contrutores.imprimir();

    }
}
