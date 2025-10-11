package com.mauadev.code.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.mauadev.code.utils.CoordUtils;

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
    String myId = you.getId();

    for (Snake s : b.getSnakes()) {
      if (myId != null && myId.equals(s.getId())) continue; 

      Coordinate eh = s.getHead();
      Coordinate[] enemyNexts = new Coordinate[] {
        new Coordinate(eh.getX(), eh.getY() + 1), 
        new Coordinate(eh.getX(), eh.getY() - 1), 
        new Coordinate(eh.getX() - 1, eh.getY()),
        new Coordinate(eh.getX() + 1, eh.getY()) 
      };

      for (Coordinate en : enemyNexts) {
        if (!inBounds(b, en)) continue;
        if (en.getX() == myNext.getX() && en.getY() == myNext.getY() && s.getLength() >= myLen) {
          return true;
        }
      }
    }
    return false;
  }


  public static Set<String> threatZonesForFlood(Board b, Snake you) {
    Set<String> threats = new HashSet<>();
    int myLen = you.getLength();
    String myId = you.getId();

    for (Snake s : b.getSnakes()) {
      if (myId != null && myId.equals(s.getId())) continue; 
      if (s.getLength() <= myLen) continue; 

      Coordinate h = s.getHead();
      Coordinate[] adj = new Coordinate[] {
        new Coordinate(h.getX(), h.getY() + 1), 
        new Coordinate(h.getX(), h.getY() - 1), 
        new Coordinate(h.getX() - 1, h.getY()),
        new Coordinate(h.getX() + 1, h.getY()) 
      };

      for (Coordinate c : adj) {
        if (inBounds(b, c)) {
          threats.add(CoordUtils.key(c));
        }
      }
    }
    return threats;
  }
}
