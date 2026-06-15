import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        
        Produtos produtos = new Produtos();

        Carrinho inst_carrinho = new Carrinho();

        Estoque instEstoque = new Estoque();

        Caixa isntcaixa = new Caixa();

        Scanner scanner = new Scanner(System.in);
        
        produtos.SetProduto("Banana", 5.0f, 2);

        inst_carrinho.colocaritemnocarrinho(produtos);
        inst_carrinho.mostrarcarrinho();

        instEstoque.addItensEstoque(produtos);
        instEstoque.mostrarItensEstoque();

        isntcaixa.passarProdutosCaixa(produtos);
        isntcaixa.passarProdutosCaixa(produtos);
        isntcaixa.passarProdutosCaixa(produtos);
        isntcaixa.passarProdutosCaixa(produtos);
        isntcaixa.passarProdutosCaixa(produtos);
        
        isntcaixa.GetTotal();
        Menu();

        int I;
        int A = 0;
        I = scanner.nextInt();
        scanner.nextLine();
        


        for(int i = 0 ; i < I ; i++ ){



        }

        inst_carrinho.mostrarcarrinho();
        scanner.close();

    }

    static void Menu(){
        System.out.println("1: Comprar Produtos \n2: Adicionar Itens ao Estoque");
        System.out.println("0: sair");
    }
}



/*if(scanner.hasNextLine() != true){
                System.out.println("Sem proxima linha");
                return;
            }
            
            
            System.out.println("qual o produto que deseja adicionar?");
            String nomeProduto = scanner.nextLine();
            
            
            System.out.println("qual a quantidade?");
            try{
                A = scanner.nextInt();
            }catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear the invalid input from the buffer
                }
            
            
            System.out.println("Qual o preco do produto?");
            float precoProduto = scanner.nextFloat();
            scanner.nextLine();

            Produtos novoProduto = new Produtos();
            int qtcProduto = A;

            novoProduto.SetProduto(nomeProduto, precoProduto, qtcProduto);
            System.out.println("produto setado");
            inst_carrinho.colocaritemnocarrinho(novoProduto);
            System.out.println("produto adicionado ao carrinho");
             */
