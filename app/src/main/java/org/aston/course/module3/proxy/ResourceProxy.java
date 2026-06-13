package org.aston.course.module3.proxy;

public class ResourceProxy implements IResource {

  private final IResource resource;
  private String content;

  public ResourceProxy(String name) {
    this.resource = new Resource(name);
  }

  @Override
  public String getContent() {
    if (content == null) {
      content = resource.getContent();
    }

    return content;
  }

  @Override
  public String getName() {
    return resource.getName();
  }
}
