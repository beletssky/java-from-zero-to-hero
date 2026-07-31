package com.course.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class Task26 {

    private Task26() {
    }

    /**
     * Возвращает слова, отсортированные в алфавитном порядке (естественный порядок строк).
     * Исходный список не модифицируется.
     *
     * <p>Пример: {@code sorted(List.of("banana", "apple", "cherry")) -> ["apple", "banana", "cherry"]}
     */
    public static List<String> sorted(List<String> words) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return Optional.ofNullable(words).orElse(new ArrayList<>()).stream().sorted().toList();
    }
}
