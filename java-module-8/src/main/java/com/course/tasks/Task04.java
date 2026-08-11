package com.course.tasks;

import java.util.function.Predicate;

/**
 * Task04 — предикат «число чётное».
 */
public final class Task04 {

  private Task04() {}

  /**
   * Возвращает Predicate, возвращающий true, если число делится на 2 без остатка.
   *
   * Пример: isEven().test(4) -> true, isEven().test(5) -> false.
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Predicate<Integer>() {
   *     @Override
   *     public boolean test(Integer n) {
   *         return n % 2 == 0;
   *     }
   * };
   *
   */

  public static Predicate<Integer> isEven() {
    return n -> n % 2 == 0;
  }
}