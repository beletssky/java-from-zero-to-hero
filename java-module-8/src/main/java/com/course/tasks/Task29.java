package com.course.tasks;

import java.util.List;

public final class Task29 {

    private Task29() {
    }

    /**
     * Возвращает страницу элементов: пропускает {@code page * size} элементов и берёт следующие {@code size}.
     * Нумерация страниц начинается с 0.
     * Исходный список не модифицируется.
     *
     * <p>Пример: {@code page(List.of("a", "b", "c", "d", "e"), 1, 2) -> ["c", "d"]}
     */
    public static List<String> page(List<String> items, int page, int size) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return items.stream().skip((long) page * size).limit(size).toList();
    }
}
