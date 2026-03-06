package estudosjava.exercicios.basico;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero:");
        int num = sc.nextInt();
        System.out.println("Seu numero é: " + num);
        for (int i = 0; i <= 10; i++) {
            System.out.println(i);
        }
        sc.close();
    }
}
