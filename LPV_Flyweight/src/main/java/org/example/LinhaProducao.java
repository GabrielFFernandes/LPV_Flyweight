package org.example;


import java.util.ArrayList;
import java.util.List;

public class LinhaProducao {
    private List<Roupa> roupas = new ArrayList<>();

    public void produzir(String tamanho, String nomeTipo, String tecido) {
        TipoRoupa tipo = RoupaFactory.getTipoRoupa(nomeTipo, tecido);
        Roupa roupa = new Roupa(tamanho, tipo);
        roupas.add(roupa);
    }

    public List<String> obterRoupas() {
        List<String> retorno = new ArrayList<>();
        for (Roupa roupa : this.roupas) {
            retorno.add(roupa.obterRoupa());
        }
        return retorno;
    }
}