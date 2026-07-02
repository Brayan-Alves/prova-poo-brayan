package view;
import model.*;

public class PedidoView {
    
    public void exibirDetalhesPedido(Pedido pedido){
        System.out.println("=======================================");
        System.out.println("Cliente: " + pedido.getCliente().getNome());
        System.out.println("Telefone: " + pedido.getCliente().getTelefone());
        System.out.println("Cpf: " + pedido.getCliente().getCpf());
        System.out.println("Realizado em: "+pedido.getDataHora().getDayOfMonth()+"/"+pedido.getDataHora().getMonth()+"/"+pedido.getDataHora().getYear()+" - "+pedido.getDataHora().getHour()+":"+pedido.getDataHora().getMinute());
        System.out.println("\nProdutos: ");
        System.out.println("--------------------------");
        for (Produto p : pedido.getProdutos()) {
            System.out.println("      Nome: "+p.getNome());
            System.out.println("      Preço: "+p.getPreco());
            System.out.println("      Tipo: "+p.getTipo());
            System.out.println("--------------------------");
        }
        System.out.println("Valor Total: "+ pedido.calcularTotal());
        System.out.println("=======================================");
    }
}
