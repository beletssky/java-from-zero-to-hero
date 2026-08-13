package com.course.task27;

import java.util.HashMap;
import java.util.Map;

/**
 * Task27 (InventoryManager): управляет складом товаров по имени.
 * Все операции по неизвестному имени бросают IllegalArgumentException.
 */
public class Task27 {

  private Map<String, Item> items = new HashMap<>();

  public void addItem(Item i) {
    if (i == null) {
      throw new IllegalArgumentException();
    }
    items.put(i.getName(), i);
  }

  public void removeItem(String name) {
    if (!items.containsKey(name)) {
      throw new IllegalArgumentException();
    }
    items.remove(name);
  }

  public void increaseQuantity(String name, int by) {
    Item item = items.get(name);
    if (item == null) {
      throw new IllegalArgumentException();
    }
    item.setQuantity(item.getQuantity() + by);
  }

  public Item getItem(String name) {
    Item item = items.get(name);
    if (item == null) {
      throw new IllegalArgumentException();
    }
    return items.get(name);
  }
}
