import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class InputManager {

    private static final Scanner input = new Scanner(System.in);

    DisplayManager displayerManager;
    //References to other classes
    //Reference to active screen (default or the menus)

    public static void main(String[] args) {
        InputManager manager = new InputManager();
        manager.runGame();
    }

    public void runGame() {

        displayerManager = new DisplayManager();

        int choice;

        do {
            displayerManager.clearScreen();
            displayerManager.showStandardScreen();

            choice = readInt();

            switch (choice) {
                case 1:
                    
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    System.out.println("Thank you for using Schrodingers Pou!");
                    break;
                default:
                    System.out.println("Invalid choice....Press enter to go back to the Main Window");
                    pause();
            }

        } while (choice != 4);

        input.close();
    }

    // Read user input
    private static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            input.nextLine();
        }

        int number = input.nextInt();
        input.nextLine();
        return number;
    }

    // Return to the main menu when Enter is pressed
    private static void pause() {
        
        input.nextLine();
    }
}
