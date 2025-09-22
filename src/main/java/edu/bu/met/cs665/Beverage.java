package edu.bu.met.cs665;

public abstract class Beverage {
  protected String name;
  protected double basePrice;

  public Beverage(String name, double basePrice) {
    this.name = name;
    this.basePrice = basePrice;
  }

  public abstract double cost();

  public String getName() { return name; }
  public double getBasePrice() { return basePrice; }
}
