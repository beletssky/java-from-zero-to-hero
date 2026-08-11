package com.course.tasks;

import java.util.Optional;

public final class Task17 {

  private Task17() {}

  /**
   * Возвращает длину имени, если оно присутствует, без использования isPresent/get.
   * Реализация должна быть основана на Optional.map().
   *
   * Примеры:
   *   nameLength(Optional.of("Anna")) -> Optional.of(4)
   *   nameLength(Optional.empty()) -> Optional.empty()
   */

  public static Optional<Integer> nameLength(Optional<String> name) {
    return name.map(String::length);
  }
}