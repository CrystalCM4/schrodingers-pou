public class DisplayManager {

    public void showStandardScreen() {
        System.out.println("Main Window:");
        System.out.println("=============");
        System.out.println("Choose one of the following options:");
        System.out.println("(1) ");
        System.out.println("(2) ");
        System.out.println("(3) ");
        System.out.println("(4) ");
        System.out.print("Enter your choice: ");
    }

    
    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}