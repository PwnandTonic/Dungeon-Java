import java.util.Random;

public class DiceRoller {
  public static void main(String[] args) {

    int numDice = Integer.parseInt(args[0]); // integer assignment for number of dice to be rolled

    int sidesDice = Integer.parseInt(args[1]); // integer assignment for sides of dice.

    Random rand =
        new Random(); // Apparently establishing this outside the loop helps create more
                      // randomness...will need to research further

    for (int i = 1;
        i <= numDice;
        i++) { // for loop that will roll each dice and then output into an array...probably need to
               // rewrite to use Array list for dynamic resizing.
      int roll = rand.nextInt(sidesDice) + 1;
      IO.println(roll);
    }
  }
}
