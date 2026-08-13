package com.course.task08;

import java.util.ArrayList;
import java.util.List;

/**
 * Слияние двух списков чередованием элементов.
 * Если один список длиннее — остаток добавляется в конец.
 */
public class Task08 {

  public List<Integer> merge(List<Integer> a, List<Integer> b) {
    if (a == null && b == null) {
      return new ArrayList<>();
    }
    if (a.isEmpty() && b.isEmpty()) {
      return new ArrayList<>();
    }
    if (a == null || a.isEmpty()) {
      return b;
    }
    if (b == null || b.isEmpty()) {
      return a;
    }
    List<Integer> result = new ArrayList<>();
    int length = a.size() + b.size();
    for (int i = 0; i < length; i++) {
      if (i < a.size()) {
        result.add(a.get(i));
      }
      if (i < b.size()) {
        result.add(b.get(i));
      }
    }
    return result;
  }
}
