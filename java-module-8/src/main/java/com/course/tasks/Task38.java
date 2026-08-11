package com.course.tasks;

import com.course.model.Employee;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task38 {

  private Task38() {}

  /**
   * Группирует сотрудников по отделу.
   * Реализация основана на Collectors.groupingBy с классификатором Employee::getDept.
   *
   * Примеры:
   *   byDept([Alice/IT, Bob/IT, Carol/HR]) -> {"IT"=[Alice, Bob], "HR"=[Carol]}
   *   byDept([]) -> {}
   */

  public static Map<String, List<Employee>> byDept(List<Employee> staff) {
    return staff.stream()
            .collect(Collectors.groupingBy(Employee::getDept));
  }
}