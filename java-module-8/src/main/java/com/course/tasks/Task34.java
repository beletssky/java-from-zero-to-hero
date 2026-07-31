package com.course.tasks;

import com.course.model.Employee;

import java.util.List;
import java.util.OptionalDouble;

public final class Task34 {

    private Task34() {
    }

    /**
     * Возвращает среднюю зарплату сотрудников или {@link OptionalDouble#empty()} для пустого списка.
     *
     * <p>Пример: сотрудники с зарплатами {@code [100, 200, 300]} → {@code OptionalDouble[200.0]}
     */
    public static OptionalDouble averageSalary(List<Employee> staff) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return staff.stream().mapToDouble(Employee::getSalary).average();
    }
}
