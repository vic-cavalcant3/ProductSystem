public class Produto {
    // atributos: características do produto (privados = só a classe mexe direto neles)
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    // construtor: roda quando você cria um novo produto (new Produto(...))
    public Produto(String _nome, double _preco, int _quantidadeEstoque){
        this.nome = _nome;
        this.preco = _preco;
        this.setQuantidadeEstoque(_quantidadeEstoque);
    }

    // simula uma compra: tira 1 do estoque, se tiver disponível
    public void comprarProduto(){
        if(getQuantidadeEstoque() == 0){
            System.out.println("Não há produto disponível em estoque");
            return;
        }
        setQuantidadeEstoque(getQuantidadeEstoque() - 1);
        System.out.println("Quantidade de estoque: " + getQuantidadeEstoque());
    }

    // mostra os dados do produto formatados na tela
    public void exibirProduto(){
        System.out.printf("Produto: %s %.2f %s", nome, preco, quantidadeEstoque);
    }

    // getters e setters: forma segura de ler e alterar os atributos privados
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
        this.preco = preco;
    }
    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}