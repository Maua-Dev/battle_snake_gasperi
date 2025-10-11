package com.mauadev.code.utils;

import java.util.*;

import com.mauadev.code.entities.Board;
import com.mauadev.code.entities.Coordinate;
import com.mauadev.code.entities.GridUtils;
import com.mauadev.code.entities.Move;
import com.mauadev.code.entities.Snake;

public class Decision {

  public Move chooseMove(Board board, Snake you) {
    Coordinate head = you.getHead();

    List<Move> legal = new ArrayList<>();
    Set<String> occNow = GridUtils.occupied(board);
    List<Coordinate> myBody = you.getBody();


    if (!myBody.isEmpty()) {
      occNow.remove(CoordUtils.key(myBody.get(myBody.size() - 1)));
    }

    Coordinate neck = (myBody.size() >= 2) ? myBody.get(1) : null;

    for (Move mv : Move.values()) {
      Coordinate nh = CoordUtils.step(head, mv);
      if (!GridUtils.inBounds(board, nh)) continue;

      if (neck != null && equalsCoord(nh, neck)) continue; 
      if (occNow.contains(CoordUtils.key(nh))) continue;
      if (GridUtils.wouldLoseHeadToHead(board, you, nh)) continue;
      legal.add(mv);
    }
    if (legal.isEmpty()) return Move.UP;

    boolean hungry = you.getHealth() < 80;
    if (hungry) {
      Coordinate food = nearestFood(board, head);
      if (food != null) {
        Set<String> blocked = GridUtils.occupied(board);
        if (!myBody.isEmpty()) blocked.remove(CoordUtils.key(myBody.get(myBody.size() - 1)));
        List<Coordinate> path = AStar.pathTo(board, head, food, blocked);
        if (path.size() >= 2) {
          Coordinate next = path.get(1);
          for (Move mv : legal) {
            if (equalsCoord(CoordUtils.step(head, mv), next)) return mv;
          }
        }
      }
    }


    Move best = null; int bestArea = -1; int bestTie = Integer.MIN_VALUE;
    for (Move mv : legal) {
      Coordinate nh = CoordUtils.step(head, mv);
      Set<String> blocked = Simulator.blockedAfterYourMove(board, you, mv);


      blocked.addAll(GridUtils.threatZonesForFlood(board, you));

      int area = FloodFill.area(board, nh, blocked);

      int tie = 0;
      if (hungry) {
        Coordinate nf = nearestFood(board, nh);
        if (nf != null) tie += (100 - CoordUtils.manhattan(nh, nf));
      }

      if (area > bestArea || (area == bestArea && tie > bestTie)) {
        bestArea = area; bestTie = tie; best = mv;
      }
    }
    return best != null ? best : legal.get(0);
  }

  private static boolean equalsCoord(Coordinate a, Coordinate b) {
    return a.getX() == b.getX() && a.getY() == b.getY();
  }

  private static Coordinate nearestFood(Board b, Coordinate from) {
    Coordinate best = null; int bestD = Integer.MAX_VALUE;
    for (Coordinate f : b.getFood()) {
      int d = CoordUtils.manhattan(from, f);
      if (d < bestD) { bestD = d; best = f; }
    }
    return best;
  }
}
