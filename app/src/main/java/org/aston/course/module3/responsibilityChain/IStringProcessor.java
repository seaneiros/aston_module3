package org.aston.course.module3.responsibilityChain;

public interface IStringProcessor {
  public void setNext(IStringProcessor processor);
  public String process(String str);
}
