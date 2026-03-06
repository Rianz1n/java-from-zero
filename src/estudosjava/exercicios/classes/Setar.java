package estudosjava.exercicios.classes;

public class Setar {
    private String nome;
    private int idade;

    public void init(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
    public void imprimir() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade); //imprime oq esta na funcao init
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

}

