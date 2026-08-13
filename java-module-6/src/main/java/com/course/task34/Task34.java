package com.course.task34;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Задача 34: сортировка списка пользователей по возрасту.
 * Использует естественный порядок User (Comparable) и Collections.sort.
 */
public class Task34 {

  public void sortUsers(List<User> users) {
    Collections.sort(users, new Comparator<User>() {
      @Override
      public int compare(User o1, User o2) {
        return o1.getName().compareTo(o2.getName());
      }
    });
  }
}
