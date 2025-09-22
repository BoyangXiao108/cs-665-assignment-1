package edu.bu.met.cs665;

public abstract class CondimentDecorator extends Beverage {
  protected final Beverage inner;

  protected CondimentDecorator(Beverage inner, String name, double price) {
    super(name, price);
    this.inner = inner;
  }

  @Override public String getName() { return inner.getName(); }
}
