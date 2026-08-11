package com.course.tasks;

/**
 * Task02 — Runnable, печатающий приветствие в System.out.
 */
public final class Task02 {

  private Task02() {}

  /**
   * Возвращает Runnable, который при вызове run() выводит в System.out строку
   * "Привет, {name}!".
   *
   * Пример: greeter("Ivan").run() печатает "Привет, Ivan!".
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Runnable() {
   *     @Override
   *     public void run() {
   *         System.out.println("Привет, " + name + "!");
   *     }
   * };
   */

  public static Runnable greeter(String name) {
    return () -> System.out.println("Привет, " + name + "!");
  }
}