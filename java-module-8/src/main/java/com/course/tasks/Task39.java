package com.course.tasks;

import com.course.model.Employee;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task39 {

  private Task39() {}

  /**
   * Считает количество сотрудников в каждом отделе.
   * Реализация основана на Collectors.groupingBy с нисходящим коллектором Collectors.counting().
   *
   * Примеры:
   *   countByDept([Alice/IT, Bob/IT, Carol/HR]) -> {"IT"=2, "HR"=1}
   *   countByDept([]) -> {}
   */

  public static Map<String, Long> countByDept(List<Employee> staff) {
    return staff.stream()
            .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
  }
}