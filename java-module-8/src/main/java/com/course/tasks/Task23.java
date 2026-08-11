package com.course.tasks;

import java.util.List;

public final class Task23 {

  private Task23() {}

  /**
   * Возвращает только чётные числа из списка, сохраняя порядок исходного списка.
   * Исходный список не модифицируется.
   *
   * Пример: evens(List.of(1, 2, 3, 4, 5)) -> [2, 4]
   */

  public static List<Integer> evens(List<Integer> numbers) {
    return numbers.stream()
            .filter(n -> n % 2 == 0)
            .toList();
  }
}