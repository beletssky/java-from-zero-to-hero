package com.course.task06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Разворот списка чисел.
 * Поддерживает два режима: возврат нового списка и разворот на месте.
 */
public class Task06 {

  public List<Integer> reverse(List<Integer> input) {
    if  (input == null || input.isEmpty() || input.size() == 1) {
      return input;
    }

    List<Integer> list = new ArrayList<>(input);
    Collections.reverse(list);
    return list;
  }

  public void reverseInPlace(List<Integer> input) {
    Collections.reverse(input);
  }
}
