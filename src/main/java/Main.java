public class Main{
    static void main(String[] args){
        // cria um produto novo chamando o construtor da classe Produto
        Produto p1 = new Produto("Geladeira Brastamp", 1999.99, 0);

        // altera os dados desse produto usando os setters
        p1.setNome("Geladeira Brastamp Frostfree");
        p1.setPreco(500);
        p1.setQuantidadeEstoque(10);

        // mostra o produto na tela
        p1.exibirProduto();

        // tenta comprar (baixa 1 do estoque)
        p1.comprarProduto();

        // cria outro produto e faz duas compras seguidas
        Produto p2 = new Produto("iPhone 14 max", 5999.99, 1);
        p2.comprarProduto();
        p2.comprarProduto(); // essa vai falhar, pois o estoque já zerou

        // "var" deixa o Java descobrir sozinho o tipo da variável (aqui é Produto)
        var p3 = new Produto("Motorola Edge", 2999.99, 4);
        p3.comprarProduto();

        // Métodos são comportamentos daquela classe
        // atributos são característica do Objeto
        // Objeto é o produto concreto e a classe é o molde
    }
}