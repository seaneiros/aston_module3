package org.aston.course.module3.decorator;

public class SugarEnhancer extends CoffeeEnhancer {

  public SugarEnhancer(IDescribable source) {
    super(source);
  }

  @Override
  public String getDescription() {
    return source.getDescription() + " with sugar";
  }
}
