public class DefaultScreen implements InputTaker {

    private final InputTaker shop = new Shop();
    private final InputTaker inventory = new Inventory();
    private final Pet pet = new Pet();
    private final InputTaker bomb = new Bomb();

    private InputTaker selectedInputTaker;
    private boolean exitSelected;

    @Override
    public void displayMenu() {
        System.out.println("Main Window:");
        System.out.println("=============");
        System.out.println("Choose one of the following options:");
        System.out.println("(1) Shop");
        System.out.println("(2) Inventory");
        System.out.println("(3) Pet");
        System.out.println("(4) Bomb");
        System.out.println("(5) Exit");
        System.out.print("Enter your choice: ");
    }

    @Override
    public boolean handleInput(String newInput) {
        selectedInputTaker = null;
        exitSelected = false;

        switch (newInput) {
            case "1":
                selectedInputTaker = shop;
                return true;
            case "2":
                selectedInputTaker = inventory;
                return true;
            case "3":
                pet.petPet();
                return true;
            case "4":
                selectedInputTaker = bomb;
                return true;
            case "5":
                exitSelected = true;
                return true;
            default:
                return false;
        }
    }

    public InputTaker getSelectedInputTaker() {
        return selectedInputTaker;
    }

    public boolean shouldExit() {
        return exitSelected;
    }
}
