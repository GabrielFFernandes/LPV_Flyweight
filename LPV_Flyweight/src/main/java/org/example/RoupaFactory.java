package org.example;


import java.util.HashMap;
import java.util.Map;

public class RoupaFactory {
    private static Map<String, TipoRoupa> tipos = new HashMap<>();

    public static TipoRoupa getTipoRoupa(String nome, String tecido) {
        String chave = nome + "_" + tecido;
        if (!tipos.containsKey(chave)) {
            tipos.put(chave, new TipoRoupa(nome, tecido));
        }
        return tipos.get(chave);
    }

    public static int getTotalTipos() {
        return tipos.size();
    }
}