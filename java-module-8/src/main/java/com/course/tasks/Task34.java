package com.course.tasks;

import com.course.model.Employee;
import java.util.List;
import java.util.OptionalDouble;

public final class Task34 {

  private Task34() {}

  /**
   * Возвращает среднюю зарплату сотрудников или OptionalDouble.empty() для пустого списка.
   *
   * Пример: сотрудники с зарплатами [100, 200, 300] → OptionalDouble[200.0]
   */

  public static OptionalDouble averageSalary(List<Employee> staff) {
    return staff.stream()
            .mapToDouble(Employee::getSalary)
            .average();
  }
}