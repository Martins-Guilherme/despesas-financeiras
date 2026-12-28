package com.financeiro.esig;

import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class TotalizadorPorCategoria implements Totalizador {
  @Override
  public Map<String, Double> totalPorCategoria(List<Despesa> despesas) {
    return despesas.stream()
        .collect(Collectors.groupingBy(Despesa::getCategoria, Collectors.summingDouble(Despesa::getValor)));
  }

}
