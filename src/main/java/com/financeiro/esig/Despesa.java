package com.financeiro.esig;

public class Despesa implements Exportavel {
  private String categoria;
  private double valor;

  public Despesa(String categoria, double valor) {
    this.categoria = categoria;
    this.valor = valor;
  }

  public String getCategoria() {
    return categoria;
  }

  public double getValor() {
    return valor;
  }

  @Override
  public String exportar() {
    return categoria + " : " + valor;
  }
}
