import java.util.ArrayList;
import java.util.Scanner;;

public class Carrinho {

    ArrayList<Produtos>baucarrinho;

    public Carrinho(){
        this.baucarrinho = new ArrayList<>();
    }


    public void colocaritemnocarrinho(Produtos novoproduto){        

        baucarrinho.add(novoproduto);
        
    }

    public void mostrarcarrinho(){

        if(baucarrinho.isEmpty()){
            System.out.println("carrinho vazio.");
            return;
        }
        
        System.out.println("Itens no carrinho:........................");
        for(int i = 0; i< baucarrinho.size(); i++ ){
            System.out.println("- " + baucarrinho.get(i).nome + " " + baucarrinho.get(i).quantidade + " " + baucarrinho.get(i).preco);
        }
    }
}
