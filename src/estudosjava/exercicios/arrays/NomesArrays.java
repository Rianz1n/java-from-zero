package estudosjava.exercicios.arrays;

import java.util.Scanner;

public class NomesArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] numeros = new int [3] ;

        for (int i = 0;   i < numeros.length ; i++){
            System.out.print ("Digite um numero : ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("===MENU===");
        for (int i = 0;  i < numeros.length ; i++){
            System.out.println(" Numero Digitados :" + numeros[i]);
        }
        sc.close();
    }
}