package estudosjava.exercicios.arrays;

public class ArraysMultidimensionais {
    public static void main(String[] args) {
        String [][] nomes = new String [5][5];
        nomes[0][0] = "ana";
        nomes[0][1] = "aline";
        nomes[0][2] = "alice";
        nomes[0][3] = "alan";
        nomes[0][4] = "allen";

        nomes[1][0] = "bia";
        nomes[1][1] = "bruna";
        nomes[1][2] = "burguer";
        nomes[1][3] = "bruno";
        nomes[1][4] = "bacon";

        nomes[2][0] = "carne";
        nomes[2][1] = "carn";
        nomes[2][2] = "car";
        nomes[2][3] = "ca";
        nomes[2][4] = "c";

        nomes[3][0] = "daniel";
        nomes[3][1] = "daniel";
        nomes[3][2] = "daniel";
        nomes[3][3] = "daniel";
        nomes[3][4] = "daniel";

        nomes[4][0] = "daniel";
        nomes[4][1] = "daniel";
        nomes[4][2] = "daniel";
        nomes[4][3] = "daniel";
        nomes[4][4] = "daniel";

        for(int i = 0;  i < nomes.length ; i++){
            for(int j = 0; j < nomes[i].length; j++){
                System.out.println(nomes[i][j]);
            }
        }

    }
}
