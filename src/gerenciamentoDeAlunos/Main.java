package gerenciamentoDeAlunos;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();

        Scanner sc = new Scanner(System.in);

        byte opçao;

        do {

            System.out.println("1. Cadastrar produto\n2. Listar produtos\n3. Atualizar preço\n4. Excluir produto\n5. Sair");
            opçao = sc.nextByte();
            sc.nextLine();

            switch (opçao){
                case 1:
                    System.out.println("DIGTE O NOME DO PRODUTO");
                    String nomeDoProduto = sc.nextLine();
                    System.out.println("PREÇO DO PRODUTO");
                    double precoDoProduto = sc.nextDouble();
                    sc.nextLine();
                    gerenciadorProdutos.cadastrarProdutos(nomeDoProduto , precoDoProduto);
                    break;
                case 2:
                    gerenciadorProdutos.listarProdutos();
                    break;
                case 3:
                    System.out.println("DIGITE O NOME DO PRODUTO QUE SERÁ ATUALIZADO");
                    String nomeDoProdutoParaAtualizar = sc.nextLine();
                    System.out.println("DIGITE O NOVO PREÇO");
                    double novoPreco = sc.nextDouble();
                    sc.nextLine();
                    gerenciadorProdutos.atualizarPreco(nomeDoProdutoParaAtualizar , novoPreco);
                    break;
                case 4:
                    System.out.println("DIGITE O NOME DO PRODUTO QUE SERÁ DELETADO");
                    String nomeParaSerDeletado = sc.nextLine();
                    gerenciadorProdutos.excluirProduto(nomeParaSerDeletado);
                    break;
                case 5:
                    System.out.println("PROGRAMA ENCERRADO...");
                    break;
                default:
                    System.out.println("OPÇÃO INVALIDA!");
                    break;

            }
        }while(opçao != 5);

    }
}
