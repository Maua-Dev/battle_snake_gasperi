package com.mauadev.code.utils;

import java.util.List;
import java.util.Set;

import com.mauadev.code.entities.Board;
import com.mauadev.code.entities.Coordinate;
import com.mauadev.code.entities.GridUtils;
import com.mauadev.code.entities.Move;
import com.mauadev.code.entities.Snake;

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
