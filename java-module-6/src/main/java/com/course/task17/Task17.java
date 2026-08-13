package com.course.task17;

import java.util.HashSet;
import java.util.Set;

/**
 * Task17: BlackList — чёрный список email-ов на HashSet.
 * allBlocked() возвращает копию, чтобы внешние мутации не влияли на состояние.
 */
public class Task17 {

  private Set<String> blocked = new HashSet<>();

  public void block(String email) {
    if (email != null){
      blocked.add(email);
    }
  }

  public boolean isBlocked(String email) {
    if (blocked.contains(email)) return true;
    return false;
  }

  public void unblock(String email) {
    if (blocked.contains(email)){
      blocked.remove(email);
    }
  }

  public Set<String> allBlocked() {
    Set<String> set = new HashSet<>();
    for (String email : blocked) {
      set.add(email);
    }
    return set;
  }
}
