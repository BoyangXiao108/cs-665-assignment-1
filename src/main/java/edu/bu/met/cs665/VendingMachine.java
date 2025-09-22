package edu.bu.met.cs665;

public class VendingMachine {
  public Beverage order(String type, int milkUnits, int sugarUnits) {
    if (milkUnits < 0 || sugarUnits < 0) throw new IllegalArgumentException("Units must be >= 0");
    if (milkUnits > 3 || sugarUnits > 3) throw new IllegalArgumentException("Each condiment max 3");
    if (milkUnits + sugarUnits > 6) throw new IllegalArgumentException("Total condiments max 6");

    Beverage drink = createBase(type);
    for (int i = 0; i < milkUnits; i++)  drink = new Milk(drink);
    for (int i = 0; i < sugarUnits; i++) drink = new Sugar(drink);
    return drink;
  }

  private Beverage createBase(String type) {
    switch (type.toLowerCase()) {
      case "espresso":        return new Espresso();
      case "americano":       return new Americano();
      case "latte macchiato": return new LatteMacchiato();
      case "black tea":       return new BlackTea();
      case "green tea":       return new GreenTea();
      case "yellow tea":      return new YellowTea();
      default:
        throw new IllegalArgumentException("Unsupported drink: " + type);
    }
  }
}
