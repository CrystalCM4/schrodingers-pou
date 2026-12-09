import java.util.ArrayList;

public class Inventory implements InputTaker {

    private ArrayList<Item> inventoryList = new ArrayList<>();
    private int wallet;
    
    private Pet pet;

    public void addToInventory(Item item)
    {
        inventoryList.add(item);
    }

    public void openInventory()
    {

    }

    public void closeInventory()
    {

    }

    public void useItem(Item item)
    {
        pet.setHunger(Pet.getHunger() + item.getFoodStat());
        pet.setCleanliness(Pet.getCleanliness() + item.bathStat());
        pet.setHappiness(Pet.getHappiness() + item.funStat());
        
        inventoryList.remove(item);
    }

    public int getWallet()
    {
        return this.wallet;
    }
    public int addWallet(int n)
    {
        this.wallet += n;
    }

    @Override
    public void displayMenu() {
        System.out.println("Inventory");
    }

    @Override
    public boolean handleInput(String newInput) {
        return false;
    }
}