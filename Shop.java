public class Shop implements InputTaker {

    @Override
    public void displayMenu() {
        System.out.println("Shop");
    }

    @Override
    public boolean handleInput(String newInput) {
        return false;
    }
}