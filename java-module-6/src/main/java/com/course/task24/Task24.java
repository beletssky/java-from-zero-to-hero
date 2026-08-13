package com.course.task24;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Task24 (GroupBySize): группирует строки по их длине.
 * Возвращает Map длина -> список строк; порядок внутри группы сохраняется из входа.
 */
public class Task24 {

  public Map<Integer, List<String>> groupByLength(List<String> input) {
    Map<Integer, List<String>> map = new HashMap<>();
    for (String s : input) {
      int length = s.length();
      map.computeIfAbsent(length, key -> new ArrayList<>()).add(s);
    }
      return map;
      }
    }
