package org.aston.course.module3.proxy;

public class Resource implements IResource {

  private final String name;

  public Resource(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public String getContent() {
    System.out.println("[" + name + "] Heavy content loading");
    return name + ": resource content";
  }
}
