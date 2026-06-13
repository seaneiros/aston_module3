package org.aston.course.module3.adapter;

public class OptionRenderer {

  public static String renderAsHtml(IOption option) {
    var builder = new StringBuilder();

    return builder
      .append("<option value=\"")
      .append(option.getValue())
      .append("\">")
      .append(option.getLabel())
      .append("</option>")
      .toString();
  }
}
