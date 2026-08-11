package com.course.tasks;

import java.util.List;

public final class Task25 {

  private Task25() {}

  /**
   * Возвращает имена длиной больше 3 символов, приведённые к верхнему регистру.
   * Порядок исходного списка сохраняется.
   *
   * Пример: longNamesUpper(List.of("Al", "Bob", "Carol", "Dave")) -> ["CAROL", "DAVE"]
   */

  public static List<String> longNamesUpper(List<String> names) {
    return names.stream()
            .filter(name -> name.length() > 3)
            .map(String::toUpperCase)
            .toList();
  }
}