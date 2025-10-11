package com.mauadev.code.utils;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import com.mauadev.code.entities.Board;
import com.mauadev.code.entities.Coordinate;
import com.mauadev.code.entities.GridUtils;

public class AStar {
      private AStar(){}

  private static final class Node implements Comparable<Node> {
    final Coordinate p; final int g; final int f; final Node parent;
    Node(Coordinate p, int g, int f, Node parent){ this.p=p; this.g=g; this.f=f; this.parent=parent; }
    @Override public int compareTo(Node o){ return Integer.compare(this.f, o.f); }
  }

  public static List<Coordinate> pathTo(Board b, Coordinate start, Coordinate goal, Set<String> blocked) {
    PriorityQueue<Node> open = new PriorityQueue<>();
    Map<String,Integer> bestG = new HashMap<>();
    open.add(new Node(start, 0, CoordUtils.manhattan(start, goal), null));
    bestG.put(CoordUtils.key(start), 0);

    while (!open.isEmpty()) {
      Node cur = open.poll();
      if (cur.p.getX()==goal.getX() && cur.p.getY()==goal.getY()) return rebuild(cur);
      for (Coordinate np : GridUtils.neighbors(b, cur.p, blocked)) {
        int ng = cur.g + 1;
        String nk = CoordUtils.key(np);
        if (ng < bestG.getOrDefault(nk, Integer.MAX_VALUE)) {
          int h = CoordUtils.manhattan(np, goal);
          open.add(new Node(np, ng, ng + h, cur));
          bestG.put(nk, ng);
        }
      }
    }
    return List.of();
  }

  private static List<Coordinate> rebuild(Node goal) {
    LinkedList<Coordinate> path = new LinkedList<>();
    for (Node n = goal; n != null; n = n.parent) path.addFirst(n.p);
    return path;
  }
}
