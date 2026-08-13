package com.course.task05;

import java.util.ArrayList;
import java.util.List;

/**
 * Список задач (TodoList).
 * Поддерживает добавление, отметку выполненной, выборку и очистку выполненных.
 */
public class Task05 {

  private List<Task> tasks = new ArrayList<>();

  public void add(String title) {
    tasks.add(new Task(title));
  }

  public void markDone(int index) {
    if (index < tasks.size()) {
      tasks.get(index).setDone(true);
    }
  }

  public List<Task> getDone() {
    List<Task> done = new ArrayList<>();
    for (Task task : tasks) {
      if (task.isDone()) {
        done.add(task);
      }
    }
    return done;
  }

  public List<Task> getPending() {
    List<Task> pendingTasks = new ArrayList<>();
    for (Task task : tasks) {
      if (!task.isDone()) {
        pendingTasks.add(task);
      }
    }
    return pendingTasks;
  }

    public void clearDone() {
      tasks.removeIf(Task::isDone);
    }

}