package com.course.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class Task24 {

  private Task24() {}

  /**
   * Возвращает список квадратов чисел исходного списка, сохраняя порядок.
   *
   * <p>Пример: {@code squares(List.of(1, 2, 3, 4)) -> [1, 4, 9, 16]}
   */
  public static List<Integer> squares(List<Integer> numbers) {
    return numbers
            .stream()
            .map(n -> n * n)
            .toList();
  }
}
