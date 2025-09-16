package org.example;

import java.math.BigDecimal;
import java.util.*;

public class Estoque {
    private final Map<Item, Integer> itens;

    public Estoque() {
        Map<Item, Integer> inicial = new LinkedHashMap<>();
        inicial.put(new Item(1, "Caneta Bic", BigDecimal.valueOf(7.99)), 10);
        inicial.put(new Item(2, "Lapis", BigDecimal.valueOf(2.99)), 10);
        inicial.put(new Item(3, "Apagador", BigDecimal.valueOf(4.99)), 10);
        this.itens = Collections.unmodifiableMap(new LinkedHashMap<>(inicial));
    }

    public Estoque(Map<Item, Integer> itens){
        Objects.requireNonNull(itens,"Mapa de itens nao pode ser nulo");
        Map<Item, Integer> copia = new LinkedHashMap<>();
        for (Map.Entry<Item, Integer> e : itens.entrySet()) {
            if (e.getKey() == null) throw new IllegalArgumentException("Chave Item nao pode ser nula");
            if (e.getValue() == null || e.getValue() < 0)
                throw new IllegalArgumentException("Quantidade invalida para item " + e.getKey());
            copia.put(e.getKey(), e.getValue());
        }
        this.itens = Collections.unmodifiableMap(copia);
    }

    public Estoque adicionarItem(Item item, int quantidade) {
        Objects.requireNonNull(item, "Item nao pode ser nulo");
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        Map<Item, Integer> novo = new LinkedHashMap<>(this.itens);
        novo.merge(item, quantidade, Integer::sum);
        return new Estoque(novo);
    }

    public Estoque removerItem(Item item) {
        Objects.requireNonNull(item, "Item nao pode ser nulo");
        if (!this.itens.containsKey(item)) throw new IllegalArgumentException("Item nao existe no estoque:  "+ item.getId());

        Map<Item, Integer> novo = new LinkedHashMap<>(this.itens);
        novo.remove(item);
        return new Estoque(novo);
    }

    public Estoque atualizarQuantidade(Item item, int novaQuantidade) {
        Objects.requireNonNull(item,"item noa pode ser nulo");

        if (!this.itens.containsKey(item)) {
            throw new IllegalArgumentException("Item nao existe no estoque");
        }
        if (novaQuantidade < 0) throw new IllegalArgumentException("Quantidade nao pode ser negativa");

        Map<Item, Integer> novo = new LinkedHashMap<>(this.itens);

        if (novaQuantidade == 0) {
            novo.remove(item);
        } else {
            novo.put(item, novaQuantidade);
        }
        return new Estoque(novo);
    }

    public Item buscarPorId(int id){
        return itens.keySet()
                .stream()
                .filter(i -> i.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item com id: " + id + "nao foi encontrado"));
    }

    public Map<Item, Integer> getItens() {
        return itens;
    }

    public void listarEstoque() {
        if (itens.isEmpty()) {
            System.out.println("Estoque vazio!");
            return;
        }

        System.out.println("=== Estoque Atual ===");
        itens.forEach((item, qtd) ->
                System.out.println("ID: " + item.getId() +
                        " | Nome: " + item.getNome() +
                        " | Preço: " + item.getPrecoUnitario() +
                        " | Quantidade: " + qtd));
    }
}
