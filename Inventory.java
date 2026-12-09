public class Inventory implements InputTaker {

    @Override
    public void displayMenu() {
        System.out.println("Inventory");
    }

    @Override
    public boolean handleInput(String newInput) {
        return false;
    }
}