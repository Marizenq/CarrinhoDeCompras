import java.math.BigDecimal;
import java.math.RoundingMode;

class ItemCarrinho {
    private Produto produto;
    private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public BigDecimal getSubtotal() {
        return produto.getPreco().multiply(new BigDecimal(quantidade));
    }

    @Override
    public String toString() {
        return produto.getNome() + " x " + quantidade + " = R$ " +
               getSubtotal().setScale(2, RoundingMode.HALF_UP);
    }
}
