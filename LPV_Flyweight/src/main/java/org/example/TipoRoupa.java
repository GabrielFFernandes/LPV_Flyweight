package org.example;

public class TipoRoupa {
    private String nome;
    private String tecido;

    public TipoRoupa(String nome, String tecido) {
        this.nome = nome;
        this.tecido = tecido;
    }

    public String getNome() {
        return nome;
    }

    public String getTecido() {
        return tecido;
    }
}