import java.util.ArrayList;

public class Estoque {

    ArrayList<Produtos>itensEstoque;

    public Estoque(){

        this.itensEstoque = new ArrayList<>();

    }

    public void addItensEstoque(Produtos estoqueprodutos){

        System.out.println("Item adicionado ao estoque: " + estoqueprodutos.nome);
        itensEstoque.add(estoqueprodutos);

    }

    public void mostrarItensEstoque(){

        System.out.println("Itens no Estoque:................");
        
        for(int I = 0; I < itensEstoque.size(); I++){

            System.out.println("" + (I+1) + ": "+ itensEstoque.get(I).nome + "\n");

        }
    }
}
