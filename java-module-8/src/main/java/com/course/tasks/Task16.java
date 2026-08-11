package com.course.tasks;

import java.util.Optional;

public final class Task16 {

  private Task16() {}

  /**
   * Возвращает содержимое Optional или строку "unknown", если значение отсутствует.
   *
   * Примеры:
   *   orUnknown(Optional.of("Kyiv")) -> "Kyiv"
   *   orUnknown(Optional.empty()) -> "unknown"
   */

  public static String orUnknown(Optional<String> value) {
    return value.orElse("unknown");
  }
}