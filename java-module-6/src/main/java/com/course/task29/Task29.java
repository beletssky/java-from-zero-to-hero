package com.course.task29;

import java.util.Iterator;
import java.util.List;

/**
 * Безопасное удаление элементов из списка через Iterator.
 * Удаляет строки короче minLen, избегая ConcurrentModificationException.
 */
public class Task29 {

  public void removeShort(List<String> input, int minLen) {
    if (minLen < 0) {
      throw  new IllegalArgumentException();
    }
    Iterator<String> it = input.iterator();
    while (it.hasNext()) {
      if (it.next().length() < minLen) {
        it.remove();
      }
    }
  }
}
