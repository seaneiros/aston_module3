package org.aston.course.module3.decorator;

public abstract class CoffeeEnhancer implements IDescribable {
  protected IDescribable source;

  public CoffeeEnhancer(IDescribable source) {
    this.source = source;
  }
}
