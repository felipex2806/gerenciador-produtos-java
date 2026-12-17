package gerenciamentoDeAlunos;

import java.util.ArrayList;

public class GerenciadorProdutos {

    ArrayList<Produto> produtos = new ArrayList<>();

    public void cadastrarProdutos(String nome, double preco) {
        Produto pd = new Produto(nome, preco);
        produtos.add(pd);
        System.out.println("cadastrado com sucesso!");
    }

    public void listarProdutos() {
        for (Produto produto : produtos) {
            produto.mostrarProduto();
        }

    }

    public void atualizarPreco(String nome, double novoPreco) {

        boolean encontrado = false;
        for (Produto produto: produtos) {
            if (produto.getNomeDoProduto().equalsIgnoreCase(nome)) {
                produto.setPreco(novoPreco);
                encontrado = true;
            }

        }
        if (encontrado){
            System.out.println("o preço foi atualizado!");
        }else{
            System.out.println("o produto não foi encontrado.");
        }

    }
    public void excluirProduto(String nome){

        boolean encontrado = false;
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNomeDoProduto().equalsIgnoreCase(nome)){
                encontrado = true;
                produtos.remove(i);
                break;
            }
        }

        if (encontrado){
            System.out.println("o produto foi excluido!");
        }else{
            System.out.println("o produto não foi encontrado.");
        }

    }



}
