import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        String[] names = {"Ezra", "Elisha", "Ian"};

        System.out.println("enter number of name");
        int userInput = myScanner.nextInt();

        try {
            String name = names[userInput];
            System.out.println("that was the last name" );
            System.out.println(name);
        }
        catch (Exception problem) {
            System.err.println("Invalid number, silly");
        }

    }
}
