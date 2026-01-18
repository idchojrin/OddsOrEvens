import java.util.Random;
import java.util.Scanner;

public class OddsOrEvens {
    public static void main(String[] args) {
        Random r = new Random();
        int number = r.nextInt(1, 3);

        showMessage("Welcome to Odds or Evens!");
        String another;

        do {
            String choice = getUserAnswer("Do you want (O)dds or (E)vens?", new String[] { "O", "E" }, "Please answer with either 'O' or 'E'." );

            showMessage("Random number = " + number);

            announceWinner(number, "O".equals(choice) ? 0 : 1);

            another = getUserAnswer("Wanna do another game? [Y]es or [N]o", new String[] { "N", "Y" }, "Please answer [Y]es or [N]o" );
        } while (another.equals("Y"));
        showMessage("Goodbye!");
    }

    private static void announceWinner(int number, int x) {
        showMessage(number % 2 == x ? "I won!" : "You won :(");
    }

    private static String getUserAnswer(String question, String[] options, String errorMessage)
    {
        String choice;
        Scanner keyboard = new Scanner(System.in);

        do {
            System.out.println(question);
            choice = keyboard.nextLine().toUpperCase();

            for (String option : options) {
                if (option.equals(choice)) {

                    return choice;
                }
            }
            System.err.println(errorMessage);
        } while (true);
    }

    private static void showMessage(String message)
    {
        System.out.println(message);
    }
}
