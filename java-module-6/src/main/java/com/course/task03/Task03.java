package com.course.task03;

import java.util.ArrayList;
import java.util.List;

/**
 * Корзина покупок: хранит товары и считает итоговую сумму.
 * Поддерживает добавление, удаление по имени и копию списка позиций.
 */
public class Task03 {

  private List<Item> items = new ArrayList<>();

  public void add(Item i) {
    items.add(i);
  }

  public void removeByName(String name) {
    for (Item item : items) {
      if (item.getName().equals(name)) {
        items.remove(item);
        break;
      }
    }
  }

  public long total() {
    long total = 0;
    for (Item item : items) {
      total += item.getPriceKopecks();
    }
    return total;
  }

  public int size() {
    return items.size();
  }

  public List<Item> items() {
    return new ArrayList<>(items);
  }
}
