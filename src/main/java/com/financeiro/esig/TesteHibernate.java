package com.financeiro.esig;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TesteHibernate {

  public static void main(String[] args) {
    SessionFactory factory = new Configuration().configure().buildSessionFactory();

    try (Session session = factory.openSession()) {
      Transaction tx = session.beginTransaction();
      session.persist(new Despesa("supermercado", 134.90));
      session.persist(new Despesa("Casa", 60.69));
      session.persist(new Despesa("Lazer", 89.50));
      tx.commit();

      List<Despesa> lista = session.createQuery("from Despesa order by id", Despesa.class).getResultList();

      double total = 0;
      for (Despesa despesa : lista) {
        System.out.printf("%d - %s: R$ %.2f%n", despesa.getId(), despesa.getCategoria(), despesa.getValor());
        total += despesa.getValor();
      }
      System.out.printf("Total: R$ %.2f%n", total);
    }
    factory.close();
  }

}
