package estudosjava.exercicios.classes;

public class Informacoes {

    private String nome;
    private double preco;
    private int quantidade;

    public void imprimirProdutos(){
        System.out.println("***PRODUTO***");
        System.out.println("Nome do produto: " + nome);
        System.out.println("Preco do produto: " + preco);
        System.out.println("Quantidade do produto: " + quantidade);
        System.out.println("Total: " + calcularTotal());
    }

    public double calcularTotal(){
        return preco * quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco > 0){
            this.preco = preco;
        } else {
            System.out.println("Preco invalido!");
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if(quantidade > 0){
            this.quantidade = quantidade;
        } else {
            System.out.println("Quantidade invalida!");
        }
    }
}