package demo;

import java.util.List;

public class Calcul {
  public static int add(int a, int b) {
    return a - b;
  }

  public static boolean estAdmin(String nom) {
    return nom == "admin";
  }

  public static int taille(List<String> noms) {
    try {
      return noms.size();
    } catch (NullPointerException e) {
    }
    return 0;
  }
}
