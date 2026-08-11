package com.course.tasks;

import java.util.NoSuchElementException;
import java.util.Optional;

public final class Task20 {

  private Task20() {}

  /**
   * Возвращает значение из Optional или бросает NoSuchElementException
   * с сообщением "значение отсутствует".
   *
   * Примеры:
   *   getOrThrow(Optional.of("ok")) -> "ok"
   *   getOrThrow(Optional.empty()) -> NoSuchElementException("значение отсутствует")
   */

  public static String getOrThrow(Optional<String> value) {
    return value.orElseThrow(() -> new NoSuchElementException("значение отсутствует"));
  }
}