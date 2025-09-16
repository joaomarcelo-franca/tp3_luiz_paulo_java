package org.example;

public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String endereco;
    private String cep;


    public Cliente(int id, String nome, String email, String telefone, String endereco, String cep) {
        if (nome.isBlank() || nome == null){
            throw new IllegalArgumentException("Nome invalido");
        }
        if (email.isBlank() || email == null){
            throw new IllegalArgumentException("Email invalido");
        }
        if (telefone.isBlank() || telefone == null){
            throw new IllegalArgumentException("Telefone invalido");
        }
        if (endereco.isBlank() || endereco == null){
            throw new IllegalArgumentException("Endereco invalido");
        }
        if (cep.isBlank() || cep == null){
            throw new IllegalArgumentException("Cep invalido");
        }


        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
        this.cep = cep;
    }

    public int getId() {
        return id;
    }



    public String getNome() {
        return nome;
    }



    public String getEmail() {
        return email;
    }



    public String getTelefone() {
        return telefone;
    }



    public String getEndereco() {
        return endereco;
    }



    public String getCep() {
        return cep;
    }



    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '\'' +
                ", endereco='" + endereco + '\'' +
                ", cep='" + cep + '\'' +
                '}';
    }
}
