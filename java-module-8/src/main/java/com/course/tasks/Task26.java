package com.course.tasks;

import java.util.List;

public final class Task26 {

  private Task26() {}

  /**
   * Возвращает слова, отсортированные в алфавитном порядке (естественный порядок строк).
   * Исходный список не модифицируется.
   *
   * Пример: sorted(List.of("banana", "apple", "cherry")) -> ["apple", "banana", "cherry"]
   */

  public static List<String> sorted(List<String> words) {
    return words.stream()
            .sorted()
            .toList();
  }
}