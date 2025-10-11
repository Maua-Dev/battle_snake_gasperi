package com.mauadev.code.utils;

import com.mauadev.code.entities.Coordinate;
import com.mauadev.code.entities.Move;

public final class CoordUtils {
  private CoordUtils(){}

  public static Coordinate up(Coordinate c)    { return new Coordinate(c.getX(), c.getY() + 1); }
  public static Coordinate down(Coordinate c)  { return new Coordinate(c.getX(), c.getY() - 1); }
  public static Coordinate left(Coordinate c)  { return new Coordinate(c.getX() - 1, c.getY()); }
  public static Coordinate right(Coordinate c) { return new Coordinate(c.getX() + 1, c.getY()); }

  public static Coordinate step(Coordinate c, Move m) {
    return switch (m) {
      case UP    -> up(c);
      case DOWN  -> down(c);
      case LEFT  -> left(c);
      case RIGHT -> right(c);
    };
  }

  public static String key(Coordinate c) { return c.getX() + "," + c.getY(); }
  public static String key(int x, int y) { return x + "," + y; }

  public static int manhattan(Coordinate a, Coordinate b) {
    return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
  }
}
