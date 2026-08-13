package com.course.task07;

import java.util.ArrayList;
import java.util.List;

/**
 * Удаление дубликатов из списка строк.
 * Возвращает новый список, сохраняет порядок первого вхождения.
 */
public class Task07 {

  public List<String> removeDuplicates(List<String> input) {
    List<String> result = new ArrayList<>();
    if (input.size() < 2) {
      return input;
    }
    for (String str : input) {
      if (result.contains(str)) continue;{
        result.add(str);
      }
    }

    return result;
  }
}
