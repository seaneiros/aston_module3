package org.aston.course.module3.adapter;

public class EntityToOptionAdapter implements IOption {
  private final Entity entity;

  public EntityToOptionAdapter(Entity entity) {
    this.entity = entity;
  }

  @Override
  public String getLabel() {
    return entity.name();
  }

  @Override
  public String getValue() {
    return String.valueOf(entity.id());
  }
}
