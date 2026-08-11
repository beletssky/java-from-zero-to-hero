package com.course.tasks;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task44 {

  private Task44() {}

  /**
   * Группирует слова по их длине.
   * Реализация основана на Collectors.groupingBy(java.util.function.Function)
   * с классификатором String::length.
   *
   * Примеры:
   *   byWordLength(["a","bb","cc","ddd"]) -> {1=["a"], 2=["bb","cc"], 3=["ddd"]}
   *   byWordLength([]) -> {}
   */

  public static Map<Integer, List<String>> byWordLength(List<String> words) {
    return words.stream()
            .collect(Collectors.groupingBy(String::length));
  }
}