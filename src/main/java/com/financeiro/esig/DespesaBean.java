package com.financeiro.esig;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named
@ViewScoped
public class DespesaBean implements Serializable {
  private String cetegoria;
  private double valor;
  private final List<Despesa> despesas = new ArrayList<>();

  public void salvar() {
    despesas.add(new Despesa(cetegoria, valor));
    cetegoria = null;
    valor = 0;
  }

  public void setDescricao(String cetegoria) {
    this.cetegoria = cetegoria;
  }

  public String getDescricao() {
    return cetegoria;
  }

  public double getValor() {
    return valor;
  }

  public void setValor(double valor) {
    this.valor = valor;
  }

  public List<Despesa> getDespesas() {
    return despesas;
  }

}
