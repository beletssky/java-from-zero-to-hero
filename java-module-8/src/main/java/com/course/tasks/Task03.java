package com.course.tasks;

import java.util.Comparator;

/**
 * Task03 — компаратор целых чисел по убыванию.
 */
public final class Task03 {

  private Task03() {}

  /**
   * Возвращает Comparator целых чисел, сортирующий по убыванию.
   * Подсказка: Comparator.reverseOrder().
   *
   * Пример: sort([1,3,2]) -> [3,2,1].
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Comparator<Integer>() {
   *     @Override
   *     public int compare(Integer a, Integer b) {
   *         return Integer.compare(b, a);
   *     }
   * };
   *
   */

  public static Comparator<Integer> descending() {
    return Comparator.reverseOrder();
  }
}