public class Chickens01 {
  public static void main(String[] args) {
    // First scenario: 5 eggs per chicken, starting with 3 chickens.
    int eggsPChkn = 5;
    int chknCount = 3;

    int T_egg = chknCount * eggsPChkn;

    chknCount++;
    T_egg += chknCount * eggsPChkn;

    chknCount /= 2;
    T_egg += chknCount * eggsPChkn;

    System.out.println(T_egg);

    eggsPChkn = 4;
    chknCount = 8;
    T_egg = chknCount * eggsPChkn;

    chknCount++;
    T_egg += chknCount * eggsPChkn;

    chknCount /= 2;
    T_egg += chknCount * eggsPChkn;

    System.out.println(T_egg);
  }
}
