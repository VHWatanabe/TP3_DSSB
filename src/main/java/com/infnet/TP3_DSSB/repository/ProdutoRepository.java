package com.infnet.TP3_DSSB.repository;

import com.infnet.TP3_DSSB.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
