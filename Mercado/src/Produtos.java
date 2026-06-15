public class Produtos {

    String nome;
    Float preco;
    int quantidade;


    void SetProduto(String nome, float preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    void GetProduto(){
        System.out.printf(" " + this.nome + " " + this.quantidade +  " " +  this.preco);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return this.nome + " " + this.quantidade + " " + this.preco;
    }

}
