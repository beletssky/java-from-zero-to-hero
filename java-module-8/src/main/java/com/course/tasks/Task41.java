package com.course.tasks;

import com.course.model.Employee;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task41 {

  private Task41() {}

  /**
   * Разделяет сотрудников на «богатых» (salary >= threshold) и «бедных».
   * Реализация основана на Collectors#partitioningBy(java.util.function.Predicate).
   *
   * ВАЖНО: Collectors#partitioningBy всегда возвращает Map с ОБОИМИ ключами
   * true и false, даже если один из списков пуст. Это отличается от
   * Collectors#groupingBy, где отсутствующие ключи просто не попадают в результат.
   *
   * Примеры:
   *   richAndPoor([Alice/100, Bob/200, Carol/150], 150)
   *       -> {true=[Bob, Carol], false=[Alice]}
   *       — Carol с зарплатой ровно на границе попадает в true, потому что условие >=.
   *   richAndPoor([Alice/50], 1000) -> {true=[], false=[Alice]}
   *       — оба ключа присутствуют, «богатый» список пуст.
   *   richAndPoor([], 100) -> {true=[], false=[]}
   *       — на пустом входе оба ключа тоже есть.
   */

  public static Map<Boolean, List<Employee>> richAndPoor(List<Employee> staff, int threshold) {
    return staff.stream()
            .collect(Collectors.partitioningBy(e -> e.getSalary() >= threshold));
  }
}