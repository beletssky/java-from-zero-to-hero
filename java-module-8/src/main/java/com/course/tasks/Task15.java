package com.course.tasks;

import java.util.Optional;

public final class Task15 {

  private Task15() {}

  /**
   * Оборачивает потенциально null строку в Optional через Optional.ofNullable(Object).
   *
   * Примеры:
   *   wrap(null).isEmpty() == true
   *   wrap("hi").get() == "hi"
   */

  public static Optional<String> wrap(String s) {
    return Optional.ofNullable(s);
  }
}