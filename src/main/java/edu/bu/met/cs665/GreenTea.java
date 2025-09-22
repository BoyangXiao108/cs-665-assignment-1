package edu.bu.met.cs665;

public class GreenTea extends Tea {
  public GreenTea() {
    super("Green Tea", 2.00);
  }
  @Override
  public double cost() {
    return basePrice;
  }
}
