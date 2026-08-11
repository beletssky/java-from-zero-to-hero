package com.course.tasks;

import java.util.Optional;

public final class Task18 {

  private Task18() {}

  /**
   * Оставляет возраст только если он больше либо равен 18, иначе возвращает пустой Optional.
   * Реализация должна быть основана на Optional.filter().
   *
   * Примеры:
   *   onlyAdult(Optional.of(20)) -> Optional.of(20)
   *   onlyAdult(Optional.of(17)) -> Optional.empty()
   *   onlyAdult(Optional.empty()) -> Optional.empty()
   */

  public static Optional<Integer> onlyAdult(Optional<Integer> age) {
    return age.filter(a -> a >= 18);
  }
}