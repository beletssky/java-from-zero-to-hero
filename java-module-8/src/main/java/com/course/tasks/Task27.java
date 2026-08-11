package com.course.tasks;

import java.util.Comparator;
import java.util.List;

public final class Task27 {

  private Task27() {}

  /**
   * Возвращает числа, отсортированные по убыванию.
   * Исходный список не модифицируется.
   *
   * Пример: sortedDesc(List.of(3, 1, 4, 1, 5, 9, 2)) -> [9, 5, 4, 3, 2, 1, 1]
   */

  public static List<Integer> sortedDesc(List<Integer> numbers) {
    return numbers.stream()
            .sorted(Comparator.reverseOrder())
            .toList();
  }
}