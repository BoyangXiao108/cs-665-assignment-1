package edu.bu.met.cs665;

public class Sugar extends CondimentDecorator {
  public Sugar(Beverage inner) { super(inner, "Sugar", 0.50); }
  @Override public double cost() { return inner.cost() + basePrice; }
}
