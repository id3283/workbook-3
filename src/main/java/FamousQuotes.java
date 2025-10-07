import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] quotes = {
                "Life happens wherever you are, whether you make it or not.",
                "Pride is not the opposite of shame, but its source."
        };

        System.out.printf("Please select a number between 1-%d: ", quotes.length);
        int numberSelected = scanner.nextInt();

        try {
            System.out.println("\nYour Quote:" + quotes[numberSelected - 1]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("uh oh, problem: " +e );
        }
    }
}