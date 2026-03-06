package estudosjava.exercicios.arrays;

public class Arrays {
    public static void main(String[] args) {
        String [] nomes = new String [5];
        nomes[0] = "Ola";
        nomes[1] = "Arrays";
        nomes [2] = "Java";
        nomes[3] = "Isso esta dentro do numero 3";
        nomes[4] = "Isso e um objeto dentro do numero 4";
        for (int i = 0;  i <= 4 ; i++) {
            System.out.println(nomes[i]);
        }
    }
}
