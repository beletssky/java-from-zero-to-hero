package com.course.tasks;

import com.course.model.Employee;
import java.util.Comparator;

/**
 * Task07 — компаратор сотрудников по зарплате (по возрастанию).
 */

public final class Task07 {

  private Task07() {}

  /**
   * Возвращает Comparator сотрудников, сортирующий по полю salary
   * по возрастанию. Решение: Comparator.comparingInt(Employee::getSalary).
   *
   * Пример: сортировка [Alice(5000), Bob(3000)] -> [Bob(3000), Alice(5000)].
   *
   * Anonymous class version (переписать лямбдой/method reference):
   *
   * new Comparator<Employee>() {
   *     @Override
   *     public int compare(Employee a, Employee b) {
   *         return Integer.compare(a.getSalary(), b.getSalary());
   *     }
   * };
   *
   */

  public static Comparator<Employee> bySalary() {
    return Comparator.comparing(Employee::getSalary);
  }
}