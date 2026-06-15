
import java.util.ArrayList;

public class Caixa {
    
    ArrayList<Produtos>produtosnocaixa;
    

    public Caixa(){

        this.produtosnocaixa = new ArrayList<>();

    }

    public void passarProdutosCaixa(Produtos Itensdocarrinho){

        produtosnocaixa.add(Itensdocarrinho);
        System.out.println("produto adicionado ao caixa: " + Itensdocarrinho);

        
    }

    void GetTotal(){

        float vardopreco = 0;

        if(produtosnocaixa.size() <= 0){
            System.out.println("falha: get total com o array vazio");
            return;
        }
        
        for( Produtos a : produtosnocaixa){
            vardopreco += a.preco * a.quantidade;
        }

        System.out.println("Total dos Produtos: " + vardopreco);

    }

}

