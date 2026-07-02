package controller;
import model.*;
import view.*;

public class ControladorPedido{
    private Pedido pedido;
    private PedidoView view;

    public ControladorPedido(Cliente cliente) {
        this.pedido = new Pedido(cliente);
        this.view = new PedidoView();
    }

    public void adicionarProduto(Produto produto){
        if(pedido.getProdutos().isEmpty()){
            pedido.addProduto(produto);
        }else if(pedido.getProdutos().size() > 10){
            System.out.println("Máximo de produtos por pedido alcançado! (10 Produtos)");
        }else{
            pedido.addProduto(produto);
        }
    }

    public void finalizarPedido(){
        System.out.println("Pedido Finalizado com sucesso!"+
                           "    Obrigado pela Compra!"
        );
        view.exibirDetalhesPedido(pedido);
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public PedidoView getView() {
        return view;
    }

    public void setView(PedidoView view) {
        this.view = view;
    }

}
