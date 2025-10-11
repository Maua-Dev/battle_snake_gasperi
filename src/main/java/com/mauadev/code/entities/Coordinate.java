package com.mauadev.code.entities;

public final class Coordinate {
  private final int x;
  private final int y;

  public Coordinate(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public int getX() { return x; }
  public int getY() { return y; }

  /** Retorna um novo Coordinate transladado. */
  public Coordinate translate(int dx, int dy) {
    return new Coordinate(x + dx, y + dy);
  }

  @Override public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Coordinate)) return false;
    Coordinate that = (Coordinate) o;
    return x == that.x && y == that.y;
  }
}