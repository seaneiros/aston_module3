package org.aston.course.module3.responsibilityChain;

public class Repeat2TimesProcessor extends InputProcessor {

  @Override
  public String process(String str) {
    if (str.length() < 10) {
      return str.repeat(2);
    } else {
      return nextHandler != null ? nextHandler.process(str) : str;
    }
  }
}
