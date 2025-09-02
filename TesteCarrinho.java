import java.math.BigDecimal;

public class TesteCarrinho {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", new BigDecimal("3499.99"));
        Produto p2 = new Produto("Mouse", new BigDecimal("89.90"));
        Produto p3 = new Produto("Teclado", new BigDecimal("159.50"));

        CarrinhoCompras carrinho = new CarrinhoCompras();
        carrinho.adicionarItem(p1, 1);
        carrinho.adicionarItem(p2, 2);
        carrinho.adicionarItem(p3, 1);

        carrinho.exibirCarrinho();
    }
}
