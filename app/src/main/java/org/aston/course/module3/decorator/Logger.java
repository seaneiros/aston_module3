package org.aston.course.module3.decorator;

public class Logger extends CoffeeEnhancer {

  public Logger(IDescribable source) {
    super(source);
  }

  @Override
  public String getDescription() {
    System.out.println("logging getting description");
    return source.getDescription();
  }
}
