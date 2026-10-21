import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Item> itens;
    private TipoPagamento pagamento;


    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }
    public void adicionarItem(Item item) {
        itens.add(item);
    }
    public void setPagamento(TipoPagamento pagamento) {
        this.pagamento = pagamento;
    }
    public TipoPagamento getPagamento() {
        return pagamento;
    }
    public double calcularTotal() {
        double total = 0;
        for (Item item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }
    public void exibirResumo() {
        System.out.println("\n--- Resumo do Pedido ---");
        System.out.println("Cliente: " + cliente.getNome() + " (CPF: " + cliente.getCpf() + ")");
        System.out.println("Itens:");
        for (Item item : itens) {
            System.out.printf("- %dx %s (R$ %.2f cada) = R$ %.2f\n",
                    item.getQuantidade(),
                    item.getProduto().getDescricao(),
                    item.getProduto().getPreco(),
                    item.calcularSubtotal());
        }
        System.out.printf("Total a pagar: R$ %.2f\n", calcularTotal());
        if (pagamento != null) {
            System.out.println("Forma de pagamento: " + pagamento);
        }
        System.out.println("------------------------");
    }
}