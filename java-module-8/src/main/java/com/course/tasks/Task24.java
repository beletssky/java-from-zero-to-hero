package com.course.tasks;

import java.util.List;

public final class Task24 {

  private Task24() {}

  /**
   * Возвращает список квадратов чисел исходного списка, сохраняя порядок.
   *
   * Пример: squares(List.of(1, 2, 3, 4)) -> [1, 4, 9, 16]
   */

  public static List<Integer> squares(List<Integer> numbers) {
    return numbers.stream()
            .map(n -> n * n)
            .toList();
  }
}