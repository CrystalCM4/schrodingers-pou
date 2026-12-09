import java.util.Scanner;

public class InputManager {

    private final Scanner input = new Scanner(System.in);
    private final DefaultScreen defaultScreen = new DefaultScreen();

    private InputTaker currentInputTaker = defaultScreen;

    public static void main(String[] args) {
        new InputManager().runGame();
    }

    public void runGame() {
        boolean running = true;

        while (running) {
            
            clearScreen();
            currentInputTaker.displayMenu();

            if (currentInputTaker == defaultScreen) {
                boolean inputHandled = currentInputTaker.handleInput(readInput());
                if (!inputHandled) {
                    //Currently just redraws the screen with no error report
                } else if (defaultScreen.shouldExit()) {
                    System.out.println("Thank you for using Schrodingers Pou!");
                    running = false;
                } else if (defaultScreen.getSelectedInputTaker() != null) {
                    currentInputTaker = defaultScreen.getSelectedInputTaker();
                }
            } else {
                System.out.print("Enter input (or Back to return to the main menu): ");
                String nextInput = readInput();
                if ("Back".equalsIgnoreCase(nextInput)) {
                    currentInputTaker = defaultScreen;
                } else if (!currentInputTaker.handleInput(nextInput)) {
                    System.out.println("The selected object did not handle that input.");
                }
            }
        }

        input.close();
    }

    private String readInput() {
        return input.nextLine().trim();
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}
