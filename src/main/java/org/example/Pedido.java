package org.example;

import java.math.BigDecimal;
import java.util.Map;



public class Pedido {
    private final int id;
    private final Cliente cliente;
    private final Map<Item, Integer> itemQuantidade;

    public Pedido(int id, Cliente cliente, Map<Item, Integer> itens) {
        if (null == cliente){
            throw  new IllegalArgumentException("Nao pode ser realizado pedido sem cliente");
        }
        if (itens == null){
            throw new IllegalArgumentException("Item nao pode ser nulo");
        }
        this.id = id;
        this.cliente = cliente;
        this.itemQuantidade = itens;
    }

    public Estoque confirmarPedido(Estoque estoque) {
        Estoque estoqueAtualizado = estoque;

        for (Map.Entry<Item, Integer> entry : itemQuantidade.entrySet()) {
            Item item = entry.getKey();
            int qtdPedido = entry.getValue();

            if (!estoque.getItens().containsKey(item)) {
                throw new IllegalArgumentException("Item não encontrado no estoque: " + item.getNome());
            }

            int qtdEstoque = estoque.getItens().get(item);
            if (qtdPedido > qtdEstoque) {
                throw new IllegalArgumentException("Quantidade insuficiente em estoque para o item: " + item.getNome());
            }
            estoqueAtualizado = estoqueAtualizado.atualizarQuantidade(item, qtdEstoque - qtdPedido);
            BigDecimal precoPedido = item.getPrecoUnitario().multiply(BigDecimal.valueOf(qtdPedido));
            System.out.println("Preco total do pedido " + item.getNome() + " : R$ " + precoPedido);
        }
        return estoqueAtualizado;
    }





}
