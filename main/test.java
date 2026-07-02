package main;

import controller.ControladorPedido;
import model.*;

public class test {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Brayan", "45999999999", "1111111111");
        ControladorPedido controlador = new ControladorPedido(c1);

        controlador.adicionarProduto(new Produto("Pastel", 5.99, TipoProduto.LANCHE));
        controlador.adicionarProduto(new Produto("Refri", 3.49, TipoProduto.BEBIDA));
        controlador.adicionarProduto(new Produto("Sorvete", 10.99, TipoProduto.SOBREMESA));

        controlador.finalizarPedido();
        
        
        
        
        
    }
}
