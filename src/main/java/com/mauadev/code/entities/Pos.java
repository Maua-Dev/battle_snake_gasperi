package com.mauadev.code.entities;

public final class Pos {
  public final int x, y;
  public Pos(int x, int y) { this.x = x; this.y = y; }

  public Pos up()    { return new Pos(x, y+1); }
  public Pos down()  { return new Pos(x, y-1); }
  public Pos left()  { return new Pos(x-1, y); }
  public Pos right() { return new Pos(x+1, y); }

  public Pos step(Move m) {
    return switch (m) {
      case UP -> up();
      case DOWN -> down();
      case LEFT -> left();
      case RIGHT -> right();
    };
  }

  public static int manhattan(Pos a, Pos b) {
    return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
  }

  @Override public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Pos p)) return false;
    return x == p.x && y == p.y;
  }
}