package estudosjava.exercicios.exercicio;
import estudosjava.exercicios.classes.Setar;

import java.util.Scanner;

public class Exlivre {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Setar setar = new Setar();
        setar.init("Rian", 32);


        setar.imprimir();
    }
}
