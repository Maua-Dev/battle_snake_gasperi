package com.mauadev.code.utils;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

import com.mauadev.code.entities.Board;
import com.mauadev.code.entities.Coordinate;
import com.mauadev.code.entities.GridUtils;

public class FloodFill {
     private FloodFill(){}

  public static int area(Board b, Coordinate start, Set<String> blocked) {
    if (!GridUtils.inBounds(b, start) || blocked.contains(CoordUtils.key(start))) return 0;

    Queue<Coordinate> q = new ArrayDeque<>();
    Set<String> vis = new HashSet<>();
    q.add(start); vis.add(CoordUtils.key(start));
    int count = 0;

    while (!q.isEmpty()) {
      Coordinate p = q.poll();
      count++;
      for (Coordinate np : GridUtils.neighbors(b, p, blocked)) {
        String k = CoordUtils.key(np);
        if (vis.add(k)) q.add(np);
      }
    }
    return count;
  }
}
