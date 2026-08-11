package com.course.tasks;

import com.course.model.Address;
import com.course.model.User;
import java.util.Optional;

public final class Task21 {

  private Task21() {}

  /**
   * Возвращает город пользователя. Любое из звеньев цепочки может быть null:
   * сам user, user.getAddress() или address.getCity().
   * Если хотя бы одно звено отсутствует — возвращается "город неизвестен".
   *
   * Флагман блока: лестница null-проверок из 8 строк превращается в одну цепочку
   * Optional.ofNullable(Object) + map + orElse, без единого if.
   *
   * Примеры:
   *   cityOf(null) -> "город неизвестен"
   *   cityOf(new User("Anna", null)) -> "город неизвестен"
   *   cityOf(new User("Anna", new Address(null))) -> "город неизвестен"
   *   cityOf(new User("Anna", new Address("Kyiv"))) -> "Kyiv"
   */

  public static String cityOf(User user) {
    return Optional.ofNullable(user)
            .map(User::getAddress)
            .map(Address::getCity)
            .orElse("город неизвестен");
  }
}