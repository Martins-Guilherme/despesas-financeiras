package com.financeiro.esig;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("despesas")
public class DespesaController {
  private final List<Despesa> despesas = new ArrayList<>();

  @GetMapping
  public List<Despesa> listar() {
    return despesas;
  }

  @PostMapping
  public Despesa criar(@RequestBody Despesa novaDespesa) {
    despesas.add(novaDespesa);
    return novaDespesa;
  }

}
