package org.aston.course.module3.builder;

public record OrderItem(
  Product product,
  int quantity
) {
}
