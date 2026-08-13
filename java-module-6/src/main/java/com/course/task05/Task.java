package com.course.task05;

/**
 * Задача со статусом выполнения.
 * Хранит заголовок и флаг done; по умолчанию done=false.
 */
public class Task {

  private String title;
  private boolean done;

  public Task(String title) {
    this.title = title;
    this.done = false;
  }

  public String getTitle() {
    return title;
  }

  public boolean isDone() {
    return done;
  }

  public void setDone(boolean done) {
    this.done = done;
  }

  @Override
  public boolean equals(Object o) {
      if (this == o) return true;
      if (!(o instanceof Task task)) return false;
      return this.title.equals(task.title);
  }

  @Override
  public int hashCode() {
    return title.hashCode();
  }

  @Override
  public String toString() {
    return "Task{title=" + title + ", done=" + done + '}';
  }
}
