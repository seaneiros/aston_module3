package org.aston.course.module3.responsibilityChain;

public class PrefixProcessor extends InputProcessor {
  private final String prefix;

  public PrefixProcessor(String prefix) {
    this.prefix = prefix;
  }

  @Override
  public String process(String str) {
    if (!str.startsWith(prefix)) {
      return prefix + str;
    } else {
      return nextHandler != null ? nextHandler.process(str) : str;
    }
  }
}
