package com.course.task14;

import java.util.HashSet;
import java.util.Set;

/**
 * Task14: набор разрешений (Permission) с операциями grant/revoke/has/size.
 * Дубликаты по (resource, action) поглощаются благодаря equals/hashCode в Permission.
 */
public class Task14 {

  private Set<Permission> perms = new HashSet<>();

  public void grant(Permission p) {
    perms.add(p);
  }

  public void revoke(Permission p) {
    perms.remove(p);
  }

  public boolean has(Permission p) {
    if (perms.contains(p)) {
      return true;
    }
    return false;
  }

  public int size() {
    int size = 0;
    for (Permission p : perms) {
      if (p != null) {
        size++;
      }
    }
    return size;
  }
}
