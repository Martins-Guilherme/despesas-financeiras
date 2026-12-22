package com.financeiro.esig;

public class DespesaFixa extends Despesa {
  private int diaVencimento;

  public DespesaFixa(String categoria, double valor, int diaVencimento) {
    super(categoria, valor);
    this.diaVencimento = diaVencimento;
  }

  @Override
  public String exportar() {
    return super.exportar() + " : fixa - dia: " + diaVencimento;
  }

}
