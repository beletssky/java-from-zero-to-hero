package com.course.tasks;

import java.util.List;

public final class Task28 {

    private Task28() {
    }

    /**
     * Возвращает слова без дубликатов, сохраняя порядок первого появления.
     * Исходный список не модифицируется.
     *
     * <p>Пример: {@code distinctOrdered(List.of("a", "b", "a", "c", "b")) -> ["a", "b", "c"]}
     */
    public static List<String> distinctOrdered(List<String> words) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return words.stream().distinct().toList();
    }
}
