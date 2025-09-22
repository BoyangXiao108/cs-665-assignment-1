package edu.bu.met.cs665;

public class YellowTea extends Tea {
  public YellowTea() {
    super("Yellow Tea", 2.00);
  }
  @Override
  public double cost() {
    return basePrice;
  }
}

