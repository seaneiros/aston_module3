package org.aston.course.module3.builder;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public record SimpleOrder(
  String customer,
  List<OrderItem> items
) {
  public double total() {
    return items.stream().mapToDouble(item -> item.quantity() * item.product().price()).sum();
  }
}
