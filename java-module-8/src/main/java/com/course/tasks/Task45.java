package com.course.tasks;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task45 {

  private Task45() {}

  /**
   * Считает частоту каждого слова во входном списке.
   *
   * Основная реализация — через Collectors#groupingBy(java.util.function.Function,
   * java.util.stream.Collector) с нисходящим Collectors#counting():
   *
   * words.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting()));
   *
   * Альтернативная реализация — через Collectors#toMap(java.util.function.Function,
   * java.util.function.Function, java.util.function.BinaryOperator) с merge-функцией
   * Long#sum(long, long):
   *
   * words.stream().collect(Collectors.toMap(w -> w, w -> 1L, Long::sum));
   *
   * Оба варианта дают одинаковый Map слово -> количество вхождений.
   *
   * Примеры:
   *   wordFrequency(["a","b","a","c","a"]) -> {"a"=3, "b"=1, "c"=1}
   *   wordFrequency(["only"]) -> {"only"=1}
   *   wordFrequency([]) -> {}
   */

  public static Map<String, Long> wordFrequency(List<String> words) {
    return words.stream()
            .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
  }
}