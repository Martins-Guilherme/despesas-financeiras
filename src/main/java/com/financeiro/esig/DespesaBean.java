package com.financeiro.esig;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named
@ViewScoped
public class DespesaBean implements Serializable {
  private String descricao;
  private double valor;
  private final List<Despesa> despesas = new ArrayList<>();

  public void salvar() {
    despesas.add(new Despesa(descricao, valor));
    descricao = null;
    valor = 0;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricaoString) {
    this.descricao = descricaoString;
  }

  public double getValor() {
    return valor;
  }

  public void setValor(Double valorDouble) {
    this.valor = valorDouble;
  }

  public List<Despesa> getDespesas() {
    return despesas;
  }

}
