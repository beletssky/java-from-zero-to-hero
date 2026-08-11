package com.course.tasks;

import java.util.function.Function;

/**
 * Task05 — функция, переводящая строку в верхний регистр.
 */

public final class Task05 {

  private Task05() {}

  /**
   * Возвращает Function, приводящую строку к верхнему регистру.
   * Решение — одна ссылка на метод, без стрелки: String::toUpperCase.
   *
   * Пример: toUpper().apply("hello") -> "HELLO".
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Function<String, String>() {
   *     @Override
   *     public String apply(String s) {
   *         return s.toUpperCase();
   *     }
   * };
   *
   */

  public static Function<String, String> toUpper() {
    return String::toUpperCase;
  }
}