package org.aston.course.module3.builder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleOrderBuilder implements IOrderBuilder {
  private final Map<Product, Integer> positions = new HashMap<>();
  private String customer = "";

  @Override
  public IOrderBuilder customer(String customer) {
    this.customer = customer;
    return this;
  }

  @Override
  public IOrderBuilder add(Product product, int amount) {
    positions.merge(product, amount, Integer::sum);
    return this;
  }

  @Override
  public SimpleOrder build() {
    if (!validate()) {
      System.out.println("Unable to complete order");
      return null;
    }

    List<OrderItem> items = positions.entrySet().stream().map(entry -> new OrderItem(entry.getKey(), entry.getValue())).toList();
    return new SimpleOrder(customer, items);
  }

  private boolean validate() {
    return !customer.isEmpty() && !customer.isBlank() && !positions.isEmpty();
  }
}
