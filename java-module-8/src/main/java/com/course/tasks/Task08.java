package com.course.tasks;

import com.course.model.Employee;
import java.util.Comparator;

/**
 * Task08 — компаратор сотрудников по отделу, затем по имени.
 */

public final class Task08 {

  private Task08() {}

  /**
   * Возвращает Comparator сотрудников, сортирующий сначала по dept,
   * затем по name. Решение:
   * Comparator.comparing(Employee::getDept).thenComparing(Employee::getName).
   *
   * Пример: [Bob/HR, Alice/IT, Zoe/HR] -> [Bob/HR, Zoe/HR, Alice/IT].
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Comparator<Employee>() {
   *     @Override
   *     public int compare(Employee a, Employee b) {
   *         int c = a.getDept().compareTo(b.getDept());
   *         if (c != 0) return c;
   *         return a.getName().compareTo(b.getName());
   *     }
   * };
   *
   */

  public static Comparator<Employee> byDeptThenName() {
    return Comparator.comparing(Employee::getDept).thenComparing(Employee::getName);
  }
}