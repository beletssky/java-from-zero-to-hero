package com.course.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class Task23 {

    private Task23() {
    }

    /**
     * Возвращает только чётные числа из списка, сохраняя порядок исходного списка.
     * Исходный список не модифицируется.
     *
     * <p>Пример: {@code evens(List.of(1, 2, 3, 4, 5)) -> [2, 4]}
     */
    public static List<Integer> evens(List<Integer> numbers) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return Optional.ofNullable(numbers)
                .orElse(new ArrayList<>())
                .stream()
                .filter(integer -> integer % 2 == 0)
                .toList();
    }
}
