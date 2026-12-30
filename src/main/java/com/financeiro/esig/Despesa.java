package com.financeiro.esig;

import jakarta.persistence.*;

@Entity
@Table(name = "despesas")
public class Despesa implements Exportavel {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String categoria;
  private double valor;

  public Despesa() {
  }

  public Despesa(String categoria, double valor) {
    this.categoria = categoria;
    this.valor = valor;
  }

  public String getCategoria() {
    return categoria;
  }

  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }

  public double getValor() {
    return valor;
  }

  public void setValor(double valor) {
    this.valor = valor;
  }

  public Long getId() {
    return id;
  }

  @Override
  public String exportar() {
    return categoria + " : " + valor;
  }
}
