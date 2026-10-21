import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Produto> estoque = new ArrayList<>();
        estoque.add(new Produto(Descricao.ARROZ, 22.50, 50));
        estoque.add(new Produto(Descricao.FEIJAO, 7.90, 30));
        estoque.add(new Produto(Descricao.FARINHA, 4.99, 20));
        estoque.add(new Produto(Descricao.LEITE, 4.29, 100));
        Pedido pedidoAtual = null;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n-MENU SUPERMERCADO-");
            System.out.println("1) Novo pedido");
            System.out.println("2) Realizar pagamento");
            System.out.println("0) Sair da aplicação");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Entrada inválida.");
                scanner.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("CPF do cliente: ");
                    String cpf = scanner.nextLine();
                    Cliente cliente = new Cliente(nome, cpf);
                    pedidoAtual = new Pedido(cliente);

                    boolean adicionandoProdutos = true;
                    while (adicionandoProdutos) {
                        System.out.println("\nProdutos disponíveis:");
                        for (int i = 0; i < estoque.size(); i++) {
                            Produto p = estoque.get(i);
                            System.out.printf("%d - %s (R$ %.2f) [Estoque: %d]\n",
                                    i, p.getDescricao(), p.getPreco(), p.getQuantidadeEstoque());
                        }

                        System.out.print("Escolha o número do produto (ou -1 para finalizar itens): ");
                        int prodIndex = scanner.nextInt();

                        if (prodIndex == -1) {
                            adicionandoProdutos = false;
                        } else if (prodIndex >= 0 && prodIndex < estoque.size()) {
                            Produto produtoSelecionado = estoque.get(prodIndex);
                            System.out.print("Quantidade desejada: ");
                            int qtd = scanner.nextInt();

                            if (qtd > 0 && qtd <= produtoSelecionado.getQuantidadeEstoque()) {
                                Item novoItem = new Item(produtoSelecionado, qtd);
                                pedidoAtual.adicionarItem(novoItem);
                                produtoSelecionado.reduzirEstoque(qtd);
                                System.out.println("Item adicionado com sucesso!");
                            } else {
                                System.out.println("Quantidade inválida ou estoque insuficiente.");
                            }
                        } else {
                            System.out.println("Produto não encontrado.");
                        }
                        scanner.nextLine();
                    }
                    System.out.println("Pedido criado com sucesso!");
                    break;

                case 2:
                    if (pedidoAtual == null) {
                        System.out.println("Nenhum pedido em andamento. Inicie um 'Novo pedido' primeiro.");
                    } else {
                        pedidoAtual.exibirResumo();

                        System.out.println("Formas de pagamento disponíveis:");
                        TipoPagamento[] pagamentos = TipoPagamento.values();
                        for (int i = 0; i < pagamentos.length; i++) {
                            System.out.println(i + " - " + pagamentos[i]);
                        }

                        System.out.print("Escolha a forma de pagamento: ");
                        int pagIndex = scanner.nextInt();
                        scanner.nextLine();

                        if (pagIndex >= 0 && pagIndex < pagamentos.length) {
                            pedidoAtual.setPagamento(pagamentos[pagIndex]);
                            System.out.println("\nPagamento aprovado!");
                            pedidoAtual.exibirResumo();
                            pedidoAtual = null;
                        } else {
                            System.out.println("Forma de pagamento inválida.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando aplicação...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }
}