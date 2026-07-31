package com.course.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class Task27 {

  private Task27() {}

  /**
   * Возвращает числа, отсортированные по убыванию.
   * Исходный список не модифицируется.
   *
   * <p>Пример: {@code sortedDesc(List.of(3, 1, 4, 1, 5, 9, 2)) -> [9, 5, 4, 3, 2, 1, 1]}
   */
  public static List<Integer> sortedDesc(List<Integer> numbers) {
    // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
    return Optional.ofNullable(numbers).orElse(new ArrayList<>()).stream().sorted().toList().reversed();
  }
}
