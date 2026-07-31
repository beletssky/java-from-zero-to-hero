package com.course.tasks;

import com.course.model.Employee;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class Task35 {

    private Task35() {
    }

    /**
     * Возвращает множество уникальных названий отделов, где работают сотрудники.
     *
     * <p>Пример: сотрудники в отделах {@code ["IT", "HR", "IT"]} → {@code Set.of("IT", "HR")}
     */
    public static Set<String> departments(List<Employee> staff) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return staff.stream().map(Employee::getDept).collect(Collectors.toSet());
    }
}
