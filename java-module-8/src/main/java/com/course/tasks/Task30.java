package com.course.tasks;

import java.util.List;

public final class Task30 {

    private Task30() {
    }

    /**
     * Возвращает количество слов, начинающихся с заданного префикса.
     *
     * <p>Пример: {@code countStartingWith(List.of("apple", "ant", "banana"), "a") -> 2}
     */
    public static long countStartingWith(List<String> words, String prefix) {
        // TODO: реализуй (только Stream API, без for/if/reduce/parallel)
        return words.stream().filter(word -> word.startsWith(prefix)).count();
    }
}
