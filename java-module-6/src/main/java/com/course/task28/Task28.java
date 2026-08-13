package com.course.task28;

import java.util.Arrays;

/**
 * Task28 (Anagrams): проверяет, являются ли две строки анаграммами.
 * Регистр и пробелы игнорируются; пустые строки считаются анаграммами друг друга.
 */
public class Task28 {

  public boolean areAnagrams(String a, String b) {
    if (a.isEmpty() && b.isEmpty()) {
      return true;
    }
    String atest = a.toLowerCase().replace(" ", "");
    String btest = b.toLowerCase().replace(" ", "");

    char[] aArray = atest.toCharArray();
    char[] bArray = btest.toCharArray();
    Arrays.sort(aArray);
    Arrays.sort(bArray);
    return Arrays.equals(aArray, bArray);
    }

  }
