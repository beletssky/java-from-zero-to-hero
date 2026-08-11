package com.course.tasks;

import com.course.model.Employee;
import java.util.List;
import java.util.Optional;

public final class Task22 {

  private Task22() {}

  /**
   * Ищет первого сотрудника с указанным именем в списке. Если совпадения нет — возвращает Optional.empty().
   *
   * Примеры:
   *   findByName([Anna, Bob], "Anna") -> Optional.of(Anna)
   *   findByName([Anna, Bob], "Kate") -> Optional.empty()
   *   findByName([], "Anna") -> Optional.empty()
   */

  public static Optional<Employee> findByName(List<Employee> staff, String name) {
    return staff.stream()
            .filter(e -> name.equals(e.getName()))
            .findFirst();
  }
}