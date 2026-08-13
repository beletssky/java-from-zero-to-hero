package com.course.task34;

/**
 * Пользователь с именем и возрастом.
 * Реализует естественное упорядочение по возрасту (по возрастанию).
 */
public class User implements Comparable<User> {

  private String name;
  private int age;

  public User(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  @Override
  public int compareTo(User other) {
    return this.name.compareTo(other.name);
  }

  @Override
  public String toString() {
    return "User{" + "name=" + name + ", age=" + age + '}';
  }
}
