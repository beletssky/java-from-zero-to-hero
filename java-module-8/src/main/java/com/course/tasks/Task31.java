package com.course.tasks;

import com.course.model.Employee;
import java.util.List;

public final class Task31 {

  private Task31() {}

  /**
   * Возвращает true, если у каждого сотрудника возраст не меньше 18.
   *
   * Внимание: для пустого списка возвращается true — это семантика allMatch
   * ("пустое множество удовлетворяет любому предикату"). Подумай, почему это логично.
   *
   * Пример: allAdults([Employee(age=25), Employee(age=30)]) -> true
   */

  public static boolean allAdults(List<Employee> staff) {
    return staff.stream()
            .allMatch(e -> e.getAge() >= 18);
  }
}