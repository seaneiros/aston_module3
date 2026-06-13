package org.aston.course.module3.responsibilityChain;

public class UppercaseProcessor extends InputProcessor {

  @Override
  public String process(String str) {
    String processedStr = str.toUpperCase();

    return nextHandler != null ? nextHandler.process(processedStr) : processedStr;
  }
}
