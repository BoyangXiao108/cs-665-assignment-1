package edu.bu.met.cs665;

import static org.junit.Assert.*;
import org.junit.Test;

public class VendingMachineTest {

  @Test
  public void testEspressoWithMilkAndSugarWithinLimits() {
    VendingMachine vm = new VendingMachine();
    Beverage b = vm.order("espresso", 2, 1);
    assertEquals("Espresso", b.getName());
    assertEquals(2.00 + 0.50 * 3, b.cost(), 1e-6);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testExceedSingleCondimentLimit() {
    new VendingMachine().order("americano", 4, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testExceedTotalLimit() {
    new VendingMachine().order("black tea", 3, 4);
  }

  @Test
  public void testMaxBoundary() {
      VendingMachine vm = new VendingMachine();
      Beverage b = vm.order("espresso", 3, 3);
      assertEquals(2.00 + 0.50 * 6, b.cost(), 1e-6);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNegativeMilk() {
      new VendingMachine().order("americano", -1, 2);
  }

}
