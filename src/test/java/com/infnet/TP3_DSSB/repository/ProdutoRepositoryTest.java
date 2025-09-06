package com.infnet.TP3_DSSB.repository;

import com.infnet.TP3_DSSB.domain.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProdutoRepositoryTest {

    @Autowired ProdutoRepository repo;

    @Test
    void salvaERecuperaProduto() {
        Produto p = repo.save(Produto.builder()
                .nome("Teclado")
                .preco(120.0)
                .estoque(10)
                .build());
        assertThat(repo.findById(p.getId())).isPresent();
    }
}