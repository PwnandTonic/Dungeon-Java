import java.util.Random;

public class DiceRoller {
  public static void main(String[] args) {

    int numDice = Integer.parseInt(args[0]);

    int sidesDice = Integer.parseInt(args[1]);

    Random rand = new Random();

    for (int i = 1; i <= numDice; i++) {
      int roll = rand.nextInt(sidesDice) + 1;
      IO.println(roll);
    }
  }
}
