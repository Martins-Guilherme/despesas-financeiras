package com.financeiro.esig;

import java.util.List;
import java.util.Map;

public interface Totalizador {
  Map<String, Double> totalPorCategoria(List<Despesa> despesas);
}
