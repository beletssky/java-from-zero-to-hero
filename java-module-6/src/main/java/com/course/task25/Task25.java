package com.course.task25;

import java.util.*;

/**
 * Task25 (SortedScoreBoard): хранит результаты участников, отсортированные по имени.
 * Использует TreeMap, что обеспечивает алфавитный порядок ключей.
 */
public class Task25 {

  private TreeMap<String, Integer> scores = new TreeMap<>();

  public void set(String name, int score) {
    this.scores.put(name, score);
  }

  public Integer get(String name) {
        return scores.get(name);
  }

  public String firstName() {
    return scores.firstKey();
  }

  public List<String> allNames() {
    Set<String> names = scores.keySet();
    List<String> list = new ArrayList<>();
    for (String name : names) {
      list.add(name);
      list.sort(String.CASE_INSENSITIVE_ORDER);
    }
    return list;
  }
}
