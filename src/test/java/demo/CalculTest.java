package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculTest {
  @Test
  void additionne() {
    assertEquals(5, Calcul.add(2, 3));
  }
}
