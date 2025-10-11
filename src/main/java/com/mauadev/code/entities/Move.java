package com.mauadev.code.entities;

public enum Move {
  UP, DOWN, LEFT, RIGHT;

  public String toApiMove() { return name().toLowerCase(); }
}