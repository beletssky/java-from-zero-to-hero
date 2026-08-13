package com.course.tasks;

import com.course.model.Employee;

import java.util.Comparator;
import java.util.List;

public final class Task37 {

  private Task37() {}

  /**
   * Возвращает имена {@code n} самых высокооплачиваемых сотрудников в порядке убывания зарплаты.
   *
   * <p>Пример: {@code [Alice/100, Bob/300, Carol/200]}, {@code n = 2} → {@code ["Bob", "Carol"]}
   */
  public static List<String> topEarners(List<Employee> staff, int n) {
    return staff
            .stream()
            .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
            .limit(n)
            .map(Employee::getName)
            .toList();
  }
}
