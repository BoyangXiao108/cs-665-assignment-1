package edu.bu.met.cs665;

public class BlackTea extends Tea {
  public BlackTea() { super("Black Tea", 2.00); }
  @Override public double cost() { return basePrice; }
}
