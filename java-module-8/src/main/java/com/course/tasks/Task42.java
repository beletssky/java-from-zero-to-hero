package com.course.tasks;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class Task42 {

  private Task42() {}

  /**
   * Собирает список строк в одну строку вида "[a, b, c]".
   * Реализация основана на Collectors#joining(CharSequence, CharSequence, CharSequence)
   * с разделителем ", ", префиксом "[" и суффиксом "]".
   *
   * Примеры:
   *   prettyList(["a","b","c"]) -> "[a, b, c]"
   *   prettyList(["x"]) -> "[x]"
   *   prettyList([]) -> "[]" — Collectors.joining возвращает префикс+суффикс для пустого потока.
   */

  public static String prettyList(List<String> names) {
    return names.stream()
            .collect(Collectors.joining(", ", "[", "]"));
  }
}