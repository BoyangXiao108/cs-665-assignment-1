package edu.bu.met.cs665;

public class LatteMacchiato extends Coffee {
  public LatteMacchiato() {
    super("Latte Macchiato", 2.50); // 假设基价 2.50，可根据需要调整
  }
  @Override
  public double cost() {
    return basePrice;
  }
}
