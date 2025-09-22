package edu.bu.met.cs665;

public class Americano extends Coffee {
  public Americano() { super("Americano", 2.00); }
  @Override public double cost() { return basePrice; }
}
