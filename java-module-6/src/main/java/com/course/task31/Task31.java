package com.course.task31;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Поиск ключей по заданному значению через for-each по entrySet.
 * Результат отсортирован через Collections.sort для детерминированного порядка.
 */
public class Task31 {

  public List<String> keysFor(Map<String, Integer> map, int value) {
    List<String> list = new ArrayList<String>();
    for (String key : map.keySet()) {
      if (map.get(key) == value) {
        list.add(key);
      }
      Collections.sort(list);
    }
    return list;
  }
}
