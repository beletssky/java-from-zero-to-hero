package com.course.tasks;

import java.util.List;

public final class Task25 {

    private Task25() {
    }

    /**
     * Возвращает имена длиной больше 3 символов, приведённые к верхнему регистру.
     * Порядок исходного списка сохраняется.
     *
     * <p>Пример: {@code longNamesUpper(List.of("Al", "Bob", "Carol", "Dave")) -> ["CAROL", "DAVE"]}
     */
    public static List<String> longNamesUpper(List<String> names) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return names.stream()
                .filter(String -> String.length() > 3)
                .map(String::toUpperCase)
                .toList();
    }
}
