package com.course.tasks;

import com.course.model.Employee;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task40 {

  private Task40() {}

  /**
   * Группирует сотрудников по отделу и оставляет в значении только их имена.
   * Реализация основана на Collectors#groupingBy(java.util.function.Function,
   * java.util.stream.Collector) с нисходящим коллектором
   * Collectors#mapping(java.util.function.Function, java.util.stream.Collector).
   *
   * Примеры:
   * namesByDept([Alice/IT, Bob/IT, Carol/HR]) -> {"IT"=["Alice","Bob"], "HR"=["Carol"]}
   * namesByDept([]) -> {}
   */

  public static Map<String, List<String>> namesByDept(List<Employee> staff) {
    return staff.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDept,
                    Collectors.mapping(Employee::getName, Collectors.toList())
            ));
  }
}