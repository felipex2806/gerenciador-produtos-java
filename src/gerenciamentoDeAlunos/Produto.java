package gerenciamentoDeAlunos;

public class Produto {
    private String nomeDoProduto;
    private double preco;

    public Produto(String nomeDoProduto, double preco) {
        setNomeDoProduto(nomeDoProduto);
        setPreco(preco);
    }

    public void mostrarProduto() {
        if (getPreco() <= 0 || getNomeDoProduto() == null || getNomeDoProduto().trim().isEmpty()){
            System.out.println();
        }else {
            System.out.println("{ \n  nome: " + nomeDoProduto + "\n  preço: " + preco + "$\n}");
        }
    }

    public void aumentarPreco(double percentual){
        if (percentual<=0 || percentual>100){
            System.out.println("requisição invalida");
        }else {
            double aplicaoAumento = getPreco() * percentual / 100;
            double resultado = aplicaoAumento + getPreco();
            setPreco(resultado);
        }
    }

    public void aplicarDesconto(double percetual){
        if (percetual <=0 || percetual >= 100) {
            System.out.println("requisição invalida");
        } else {
            double desconto = getPreco() * percetual / 100;
            double resultado = getPreco() - desconto;
            setPreco(resultado);
            System.out.println("Valor com desconto: " + resultado);
        }

    }

    public String getNomeDoProduto() {
        return nomeDoProduto;
    }

    public void setNomeDoProduto(String nomeDoProduto) {
        if (nomeDoProduto == null || nomeDoProduto.trim().isEmpty()) {
            System.out.println("nome do produto não pode ser vazio");
        } else {
            this.nomeDoProduto = nomeDoProduto.trim();
        }

    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("preço não pode ser menor ou = a 0");
        } else {
            this.preco = preco;
        }
    }
}
