import java.util.Random;

public class DiceRoller {
  public static void main(String[] args) {

    int numDice = Integer.parseInt(args[0]);

    int sidesDice = Integer.parseInt(args[1]);

    int[] roll;

    for (int i = 1; i <= numDice; i++)
        Random rand = new Random();
        roll = rand.nextInt(sidesDice) + 1;


  }
}
