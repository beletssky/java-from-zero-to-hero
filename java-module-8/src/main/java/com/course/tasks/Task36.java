package com.course.tasks;

import com.course.model.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Task36 {

    private Task36() {
    }

    /**
     * Возвращает отображение «имя сотрудника → зарплата».
     * Согласно спецификации, имена сотрудников уникальны, поэтому конфликтов ключей не будет.
     *
     * <p>Пример: {@code [Alice/100, Bob/200]} → {@code {"Alice"=100, "Bob"=200}}
     */
    public static Map<String, Integer> salaryByName(List<Employee> staff) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return staff.stream().collect(Collectors.toMap(Employee::getName, Employee::getSalary));
    }
}
