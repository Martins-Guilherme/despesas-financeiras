package com.financeiro.esig;

public class DespesaParcelada extends Despesa {
  private int parcelas;

  public DespesaParcelada(String categoria, double valor, int parcelas) {
    super(categoria, valor);
    this.parcelas = parcelas;
  }

  @Override
  public String exportar() {
    return super.exportar() + " : parcelas : " + parcelas + "x";
  }

}
