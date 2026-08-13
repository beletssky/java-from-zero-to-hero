package com.course.task09;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Топ-N наибольших чисел из списка.
 * Возвращает новый список в убывающем порядке, входной не изменяется.
 */
public class Task09 {

  public List<Integer> topN(List<Integer> input, int n) {

    if (input == null || input.size() == 0 || input.isEmpty()) {
      return Collections.emptyList();
    }

    List<Integer> result = new ArrayList<>(input);
    result.sort(Collections.reverseOrder());

    if (n > result.size()) {
      n = result.size();
    }

    return result.subList(0, n);

  }
}
