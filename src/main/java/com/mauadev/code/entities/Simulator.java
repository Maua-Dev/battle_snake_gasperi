package com.mauadev.code.entities;

import java.util.List;
import java.util.Set;

public class Simulator {
      private Simulator(){}

  public static Set<String> blockedAfterYourMove(Board b, Snake you, Move mv) {
    Coordinate head = you.getHead();
    Coordinate nh = CoordUtils.step(head, mv);

    Set<String> blocked = GridUtils.occupied(b);

    List<Coordinate> body = you.getBody();
    if (!body.isEmpty()) {
      Coordinate tail = body.get(body.size() - 1);
      blocked.remove(CoordUtils.key(tail));
    }

    blocked.add(CoordUtils.key(nh));
    return blocked;
  }
}
