package com.financeiro.esig;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DespesaRepository extends JpaRepository<Despesa, Long> {
  List<Despesa> findByCategoria(String categoria);
}
