package com.course.tasks;

import java.util.Optional;
import java.util.function.Consumer;

public final class Task19 {

  private Task19() {}

  /**
   * Если значение присутствует, передаёт его в Consumer; иначе ничего не делает.
   * Реализация должна быть основана на Optional.ifPresent(Consumer).
   *
   * Примеры:
   *   ifPresentPrint(Optional.of("hi"), System.out::println) — печатает "hi".
   *   ifPresentPrint(Optional.empty(), System.out::println) — ничего не печатает.
   */

  public static void ifPresentPrint(Optional<String> value, Consumer<String> out) {
    value.ifPresent(out);
  }
}