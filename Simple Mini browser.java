import java.util.Scanner;
import java.util.Stack;

public class MiniBrowser {
    public static void main(String[] args) throws Exception {
        Scanner inputx = new Scanner(System.in);
        String answer = "1";
        Stack<String> urls = new Stack<>();

        System.out.println("\n1. Enter the URL");
        System.out.println("2. Back to previous URL");
        System.out.println("3. Show the current URL");
        System.out.println("4. Show the history of URLs visited");
        System.out.println("5. Exit the program");

        do {
            System.out.print("\nEnter your choice (1-5): ");
            answer = inputx.nextLine();

            if (answer.equals("1")) {
                System.out.print("Enter URL: ");
                String url = inputx.nextLine();
                urls.push(url);
                System.out.println(url + " added to history.");

            } else if (answer.equals("2")) {
                if (urls.size() > 1) {
                    urls.pop();
                    System.out.println("Current URL: " + urls.peek());
                } else if (urls.size() == 1) {
                    System.out.println("No way back to previous URL.");
                } else {
                    System.out.println("No URL visited yet.");
                }

            } else if (answer.equals("3")) {
                if (!urls.isEmpty()) {
                    System.out.println("Current URL: " + urls.peek());
                } else {
                    System.out.println("No URL visited yet.");
                }

            } else if (answer.equals("4")) {
                if (!urls.isEmpty()) {
                    System.out.println("History of URLs visited:");
                    for (String u : urls) {
                        System.out.println("- " + u);
                    }
                } else {
                    System.out.println("No history yet.");
                }

            } else if (!answer.equals("5")) {
                System.out.println("Invalid choice. Please enter 1–5.");
            }

        } while (!answer.equals("5"));

        System.out.println("Exiting the program...");
        inputx.close();
    }
}
