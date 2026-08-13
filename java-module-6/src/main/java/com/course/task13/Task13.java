package com.course.task13;

import java.util.HashSet;
import java.util.Set;

/**
 * Task13: операции над множествами — пересечение, объединение, разность.
 * Возвращает новые Set, входные множества не модифицируются.
 */
public class Task13 {

  public Set<Integer> intersection(Set<Integer> a, Set<Integer> b) {
    Set<Integer> intersection = new HashSet<>(a);
    intersection.retainAll(b);
    return intersection;
  }

  public Set<Integer> union(Set<Integer> a, Set<Integer> b) {
    Set<Integer> union = new HashSet<>(a);
    union.addAll(b);
    return union;
  }

  public Set<Integer> difference(Set<Integer> a, Set<Integer> b) {
    Set<Integer> difference = new HashSet<>(a);
    difference.removeAll(b);
    return difference;
  }
}
