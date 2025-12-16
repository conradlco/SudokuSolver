package org.conradlco.games.sudoku.game;

import java.util.Objects;

public class Pair<K, V> {
  private K key;
  private V value;

  public Pair(K key, V value) {
    this.key = key;
    this.value = value;
  }

  public K getKey() {
    return this.key;
  }

  public V getValue() {
    return this.value;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Pair)) {
      return false;
    }

    Pair<K, V> compare = (Pair) obj;

    return compare.getKey().equals(this.key) && compare.getValue().equals(this.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(key, value);
  }

  @Override
  public String toString() {
    return "{" + this.key + ", " + this.value + "}";
  }
}
