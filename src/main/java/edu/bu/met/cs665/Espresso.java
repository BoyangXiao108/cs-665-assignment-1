package edu.bu.met.cs665;

public class Espresso extends Coffee {
  public Espresso() { super("Espresso", 2.00); }
  @Override public double cost() { return basePrice; }
}
