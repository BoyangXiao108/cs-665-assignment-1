package edu.bu.met.cs665;

public class Milk extends CondimentDecorator {
  public Milk(Beverage inner) { super(inner, "Milk", 0.50); }
  @Override public double cost() { return inner.cost() + basePrice; }
}
