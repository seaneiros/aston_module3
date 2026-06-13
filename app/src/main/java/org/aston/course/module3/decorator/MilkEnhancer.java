package org.aston.course.module3.decorator;

public class MilkEnhancer extends CoffeeEnhancer {

  public MilkEnhancer(IDescribable source) {
    super(source);
  }

  @Override
  public String getDescription() {
    return source.getDescription() + " with milk";
  }
}
