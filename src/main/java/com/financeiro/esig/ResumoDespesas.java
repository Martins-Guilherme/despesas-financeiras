package com.financeiro.esig;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResumoDespesas {

  public static Despesa criarDespesaSegura(String categoria, String textoValor) {
    try {
      double valor = Double.parseDouble(textoValor);
      if (valor < 0) {
        throw new IllegalArgumentException("Valor não pode ser negativo: " + valor);
      }
      return new Despesa(categoria, valor);
    } catch (NumberFormatException e) {
      System.out.println("Valor inválido para " + categoria + " : '" + textoValor + "'");
      return null;
    }

  }

  public static double somarDespesas(List<Despesa> despesas) {
    double totalGeral = 0;
    for (Despesa despesa : despesas) {
      totalGeral += despesa.getValor();
    }
    return totalGeral;
  }

  public static Map<String, Double> somarPorCategoria(List<Despesa> despesas) {
    Map<String, Double> totalPorCategoria = new HashMap<>();
    for (Despesa despesa : despesas) {
      String categoria = despesa.getCategoria();
      double somaAtual = totalPorCategoria.getOrDefault(categoria, 0.0);
      totalPorCategoria.put(categoria, somaAtual + despesa.getValor());
    }
    return totalPorCategoria;
  }

  public static void main(String[] args) {
    List<Despesa> despesas = new ArrayList<>(List.of(
        new Despesa("Supermercado", 134.90),
        new Despesa("Casa", 60.69),
        new Despesa("Lazer", 89.50),
        new Despesa("Supermercado", 20.00)));

    double totalGeral = somarDespesas(despesas);
    Map<String, Double> somarMap = somarPorCategoria(despesas);

    System.out.printf("Total geral: R$ %.2f%n", totalGeral);
    for (Map.Entry<String, Double> e : somarMap.entrySet()) {
      System.out.printf("%s : R$ %.2f%n", e.getKey(), e.getValue());
    }

    try {
      criarDespesaSegura("Lazer", "-10");
    } catch (IllegalArgumentException e) {
      System.out.println("Capturado: " + e.getMessage());
    }

  }
}
