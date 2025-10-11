package com.mauadev.code.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GridUtils {
      private GridUtils(){}

  public static boolean inBounds(Board b, Coordinate p) {
    return p.getX() >= 0 && p.getX() < b.getWidth() && p.getY() >= 0 && p.getY() < b.getHeight();
  }

  public static Set<String> occupied(Board b) {
    Set<String> occ = new HashSet<>();
    for (Snake s : b.getSnakes()) {
      for (Coordinate seg : s.getBody()) occ.add(CoordUtils.key(seg));
    }
    return occ;
  }

  public static boolean isFood(Board b, Coordinate p) {
    for (Coordinate f : b.getFood()) if (f.getX()==p.getX() && f.getY()==p.getY()) return true;
    return false;
  }

  public static List<Coordinate> neighbors(Board b, Coordinate p, Set<String> blocked) {
    List<Coordinate> res = new ArrayList<>(4);
    Coordinate[] cand = new Coordinate[] {
      CoordUtils.up(p), CoordUtils.down(p), CoordUtils.left(p), CoordUtils.right(p)
    };
    for (Coordinate q : cand) if (inBounds(b,q) && !blocked.contains(CoordUtils.key(q))) res.add(q);
    return res;
  }

  public static boolean wouldLoseHeadToHead(Board b, Snake you, Coordinate myNext) {
    int myLen = you.getLength();
    for (Snake s : b.getSnakes()) {
      if (s == you) continue;
      Coordinate eh = s.getHead();
      Coordinate[] enemyNexts = new Coordinate[] {
        CoordUtils.up(eh), CoordUtils.down(eh), CoordUtils.left(eh), CoordUtils.right(eh)
      };
      for (Coordinate en : enemyNexts) {
        if (!inBounds(b, en)) continue;
        if (en.getX()==myNext.getX() && en.getY()==myNext.getY() && s.getLength()>=myLen) return true;
      }
    }
    return false;
  }
}
