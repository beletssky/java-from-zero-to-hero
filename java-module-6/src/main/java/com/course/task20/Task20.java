package com.course.task20;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Task20 (WordFrequency): подсчёт частоты слов в списке.
 * Возвращает Map слово -> количество вхождений. Входной список не изменяет.
 */
public class Task20 {

  public Map<String, Integer> countWords(List<String> words) {
    Map<String, Integer> map = new HashMap<>();
    for (String word : words) {
      map.put(word, map.getOrDefault(word, 0) + 1);
    }
    return map;
  }
}
