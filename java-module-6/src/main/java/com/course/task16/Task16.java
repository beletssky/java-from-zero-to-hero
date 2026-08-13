package com.course.task16;

import java.util.HashSet;
import java.util.Set;

/**
 * Task16: LetterCounter — множество уникальных букв строки в нижнем регистре.
 * Пробелы пропускаются, null приводит к IllegalArgumentException.
 */
public class Task16 {

  public Set<Character> uniqueLetters(String s) {
    if (s == null) {
      throw new IllegalArgumentException();
    }
    Set<Character> set = new HashSet<>();
    for (Character c : s.toCharArray()) {
      if (c.equals(' ')) continue; {};
      set.add(Character.toLowerCase(c));
    }
    return set;
  }
}
