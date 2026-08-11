package com.course.tasks;

import java.util.List;

public final class Task33 {

  private Task33() {}

  /**
   * Возвращает суммарную длину всех строк в списке.
   *
   * reduce запрещён — используем sum() на IntStream (mapToInt(String::length).sum()).
   *
   * Пример: totalLength(List.of("ab", "cde", "f")) -> 6
   */

  public static int totalLength(List<String> words) {
    return words.stream()
            .mapToInt(String::length)
            .sum();
  }
}