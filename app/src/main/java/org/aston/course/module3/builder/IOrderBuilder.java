package org.aston.course.module3.builder;

public interface IOrderBuilder {
  public IOrderBuilder customer(String customer);
  public IOrderBuilder add(Product product, int amount);
  public SimpleOrder build();
}
