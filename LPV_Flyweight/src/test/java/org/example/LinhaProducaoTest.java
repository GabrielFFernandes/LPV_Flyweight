package org.example;


import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class LinhaProducaoTest {

    @Test
    public void deveRetornarRoupasProduzidas() {
        LinhaProducao linha = new LinhaProducao();
        linha.produzir("P", "Camiseta", "Algodão");
        linha.produzir("M", "Camiseta", "Algodão");
        linha.produzir("G", "Calça", "Jeans");

        List<String> resultadoEsperado = Arrays.asList(
                "Roupa{tamanho='P', tipo='Camiseta', tecido='Algodão'}",
                "Roupa{tamanho='M', tipo='Camiseta', tecido='Algodão'}",
                "Roupa{tamanho='G', tipo='Calça', tecido='Jeans'}"
        );

        assertEquals(resultadoEsperado, linha.obterRoupas());
    }

    @Test
    public void deveRetornarTotalTiposRoupasExistentes() {
        LinhaProducao linha = new LinhaProducao();

        linha.produzir("P", "Camiseta", "Algodão");
        linha.produzir("M", "Camiseta", "Algodão");
        linha.produzir("G", "Camiseta", "Algodão");

        linha.produzir("GG", "Bermuda", "Poliéster");

        assertEquals(2, RoupaFactory.getTotalTipos());
    }
}