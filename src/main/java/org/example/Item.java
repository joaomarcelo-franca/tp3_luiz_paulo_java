package org.example;

import java.math.BigDecimal;
import java.util.Objects;

public class Item {
    private final int id;
    private final String nome;
    private final BigDecimal precoUnitario;

    public Item(int id, String nome, BigDecimal precoUnitario) {

        Objects.requireNonNull(nome, "Nome nao pode ser nulo");
        Objects.requireNonNull(precoUnitario, "Preco nao pode ser nulo");

        if (nome.isBlank())
            throw new IllegalArgumentException("Nome nao pode ser vazio");
        if (precoUnitario.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Preco nao pode ser negativo");
        if (id <= 0){
            throw new IllegalArgumentException("ID nao pode ser menor ou igual a zero");
        }


        this.id = id;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public Item reajustarPreco(BigDecimal novoPreco){
        return new Item(this.id,this.nome,novoPreco);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public Item atualizarNome(String nome){
        return new Item(this.id, nome,this.precoUnitario);
    }

    @Override
    public String toString() {
        return "Item{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", precoUnitario=" + precoUnitario +
                '}';
    }
}
