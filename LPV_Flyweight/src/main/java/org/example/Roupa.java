package org.example;


public class Roupa {
    private String tamanho;
    private TipoRoupa tipoRoupa;

    public Roupa(String tamanho, TipoRoupa tipoRoupa) {
        this.tamanho = tamanho;
        this.tipoRoupa = tipoRoupa;
    }

    public String obterRoupa() {
        return "Roupa{" +
                "tamanho='" + this.tamanho + '\'' +
                ", tipo='" + this.tipoRoupa.getNome() + '\'' +
                ", tecido='" + this.tipoRoupa.getTecido() + '\'' +
                '}';
    }
}