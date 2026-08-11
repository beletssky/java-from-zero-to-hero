package com.course.tasks;

import java.util.List;
import java.util.function.Supplier;
import java.util.ArrayList; // Добавил импорт, он понадобится для решения!

/**
 * Task06 — фабрика пустых списков.
 */

public final class Task06 {

  private Task06() {}

  /**
   * Возвращает Supplier, создающий новый пустой ArrayList.
   * Решение — строго ссылка на конструктор: ArrayList::new.
   *
   * Пример: listFactory().get() -> new ArrayList<>() (пустой).
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Supplier<List<String>>() {
   *     @Override
   *     public List<String> get() {
   *         return new ArrayList<>();
   *     }
   * };
   *
   */

  public static Supplier<List<String>> listFactory() {
    return ArrayList::new;
  }
}