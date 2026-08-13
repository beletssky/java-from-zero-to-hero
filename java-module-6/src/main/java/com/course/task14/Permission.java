package com.course.task14;

import java.util.Objects;

/**
 * Permission: пара (ресурс, действие).
 * equals/hashCode основаны на обоих полях, чтобы дубли корректно поглощались Set.
 */
public class Permission {

  private String resource;
  private String action;

  public Permission(String resource, String action) {
    this.resource = resource;
    this.action = action;
  }

  public String getResource() {
    return resource;
  }

  public String getAction() {
    return action;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Permission permission = (Permission) o;
    return Objects.equals(resource, permission.resource) && Objects.equals(action, permission.action);
  }

  @Override
  public int hashCode() {
    return Objects.hash(resource, action);
  }

  @Override
  public String toString() {
    return  "Permission{resource='" + resource + "', action='" + action + "'}";
  }
}
