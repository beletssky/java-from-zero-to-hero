package com.course.task32;

import java.util.Collection;
import java.util.Iterator;

/**
 * Описание коллекции через явный Iterator API (c.iterator(), hasNext, next).
 * Формат: "Collection size=N, items: [a, b, c]" или "Collection is empty".
 */
public class Task32 {

  public String describe(Collection<String> c) {
    if (c == null || c.isEmpty()) {
      return "Collection is empty";
    }

    StringBuilder  result = new StringBuilder();
    result.append("Collection size=").append(c.size()).append(", items: [");

    Iterator<String> API = c.iterator();
    while(API.hasNext()){
      result.append(API.next());
      if (API.hasNext()) {
        result.append(", ");
      }
    }
    result.append("]");

    return result.toString();
  }
}
