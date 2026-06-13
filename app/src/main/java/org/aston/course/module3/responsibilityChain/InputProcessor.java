package org.aston.course.module3.responsibilityChain;

public abstract class InputProcessor implements IStringProcessor {
  protected IStringProcessor nextHandler;

  @Override
  public void setNext(IStringProcessor processor) {
    nextHandler = processor;
  }
}
