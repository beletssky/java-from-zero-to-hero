package com.course.task04;

import java.util.ArrayList;
import java.util.List;

/**
 * Фильтрация строк по минимальной длине.
 * Возвращает новый список, входной список не изменяется.
 */
public class Task04 {

  public List<String> filterByLength(List<String> input, int minLen) {
    if  (input == null || input.isEmpty()) {
      return new  ArrayList<>();
    }
    List<String> result = new ArrayList<>();
    for (int i = 0; i < input.size(); i++) {
      if (input.get(i).length() >= minLen) {
        result.add(input.get(i));
      }
    }
    return result;
  }
}
