package com.course.task02;

import java.util.*;

/**
 * Статистика по списку чисел.
 * Поддерживает сумму, среднее, максимум и минимум.
 */
public class Task02 {

  private List<Integer> nums = new ArrayList<>();

  public void add(int n) {
    nums.add(n);
  }

  public int sum() {
    int sum = 0;
    for (int n : nums) {
      sum += n;
    }
    return sum;
  }

  public double average() {
    if (nums.isEmpty()) {
      return 0.0;
    }
    return (double) sum() / nums.size();
  }

  public int max() {
    if (nums == null || nums.isEmpty()){
      throw new NoSuchElementException();
    }
    return Collections.max(nums);
  }

  public int min() {
    if (nums == null || nums.isEmpty()){
      throw new NoSuchElementException();
    }
    return Collections.min(nums);
  }
}
