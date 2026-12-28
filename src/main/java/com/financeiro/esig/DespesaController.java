package com.financeiro.esig;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/despesas")
public class DespesaController {

  private final DespesaRepository repository;
  private final Totalizador totalizador;

  public DespesaController(DespesaRepository repository, Totalizador totalizador) {
    this.totalizador = totalizador;
    this.repository = repository;
  }

  @GetMapping
  public List<Despesa> listar() {
    return repository.findAll();
  }

  @PostMapping
  public Despesa criar(@RequestBody Despesa novaDespesa) {
    return repository.save(novaDespesa);
  }

  @GetMapping("/total-por-categoria")
  public Map<String, Double> totalPorCategoria() {
    return totalizador.totalPorCategoria(repository.findAll());
  }

  @GetMapping("/categoria/{categoria}")
  public List<Despesa> buscarPorCategoria(@PathVariable String categoria){
    return repository.findByCategoria(categoria);
  }


}
