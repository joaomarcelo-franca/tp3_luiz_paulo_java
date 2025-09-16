package org.example;

import java.math.BigDecimal;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Estoque estoque1 = new Estoque();
        // Criar novos produtos
        Item caderno = new Item(4, "Caderno", BigDecimal.valueOf(12.50));
        Item borracha = new Item(5, "Borracha", BigDecimal.valueOf(1.50));

        // adicionar cria NOVO estoque (estoque1 permanece igual)
        Estoque estoque2 = estoque1.adicionarItem(caderno, 15);
        estoque2 = estoque2.adicionarItem(borracha, 30);

        Cliente cliente1 = new Cliente(1, "Jose", "email@.com", "21997591090", "Rua Zeze", "22790671");

        estoque2.listarEstoque();
        Map<Item , Integer> itemPedido1 = new HashMap<>();
        itemPedido1.put(borracha, 19);
        itemPedido1.put(caderno,14);
        Pedido pedido1 = new Pedido(1, cliente1, itemPedido1);
        estoque2 = pedido1.confirmarPedido(estoque2);
        estoque2.listarEstoque();
    }
}