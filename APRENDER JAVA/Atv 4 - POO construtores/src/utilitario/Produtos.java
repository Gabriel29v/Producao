package utilitario;

public class Produtos {

    public String nome;
    public double preco;
    public int quantidade;

    public Produtos (String nome, Double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

public Double totalestoque(){

        return preco * quantidade;
}

public void addProdutos (int quantidade){
        this.quantidade += quantidade;
}

public void rmvprdutos(int quantidade){
        this.quantidade -= quantidade;

}

    public String toString() {
        return "Nome: " + nome +
                ", Preço: " + preco +
                ", Quantidade: " + quantidade +
                ", Total em estoque: R$" + totalestoque();
    }



}




