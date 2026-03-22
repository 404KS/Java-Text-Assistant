import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n🧠 Java Text Assistant Started");
        System.out.println("Type 'help' to see commands");

        while (true) {
            System.out.print("\nEnter command → ");
            String input = scanner.nextLine().toLowerCase().trim();

            if (input.equals("exit") || input.equals("quit")) {
                System.out.println("👋 Goodbye!");
                break;
            }

            CommandHandler.handleCommand(input);
        }

        scanner.close();
    }
}