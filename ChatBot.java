import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("🤖 Hello! I'm JavaBot. Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            input = scanner.nextLine().toLowerCase();

            if (input.contains("hi") || input.contains("hello")) {
                System.out.println("JavaBot: Hi there!");
            } else if (input.contains("how are you")) {
                System.out.println("JavaBot: I'm just code, but I'm doing great!");
            } else if (input.contains("your name")) {
                System.out.println("JavaBot: I'm JavaBot, your simple AI friend.");
            } else if (input.contains("bye")) {
                System.out.println("JavaBot: Goodbye! 👋");
                break;
            } else {
                System.out.println("JavaBot: Sorry, I don't understand that.");
            }
        }

        scanner.close();
    }
}
