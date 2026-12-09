import java.util.ArrayList;

public class Inventory implements InputTaker {

    private ArrayList<Item> inventoryList = new ArrayList<>();
    private int wallet;
    
    public static Inventory reference;
    public Inventory()
    {
        reference = this;
    }

    public void addToInventory(Item item)
    {
        inventoryList.add(item);
    }

    public void openInventory()
    {
        System.out.println("Wallet: " + wallet + " coins");

        if (inventoryList.size() == 0)
        {
            System.out.println("Inventory is empty.");
        }
        else 
        {
            for (int i = 0; i < inventoryList.size(); i++)
            {
                Item item = inventoryList.get(i);

                System.out.println((i + 1) + ". " + item[i].getName() + " (" 
                    + item[i].getFoodStat() + " Food, " + item[i].getBathStat() + " Bath, "
                    + item[i].getFunStat() + " Fun)");
            }
        }
    }

    public void useItem(String input)
    {
        int choice;
        try
        {
            choice = Integer.parseInt(input) - 1;
        }
        catch (NumberFormatException e)
        {
            return false;
        }
        
        if (choice < 0 || choice >= inventoryList.size()) return false;
        Item item = inventoryList[choice];

        Pet.reference.setHunger(Pet.reference.getHunger() + item.getFoodStat());
        Pet.reference.setCleanliness(Pet.reference.getCleanliness() + item.getBathStat());
        Pet.reference.setHappiness(Pet.reference.getHappiness() + item.getFunStat());
        
        inventoryList.remove(choice);
        return true;
    }

    public int getWallet()
    {
        return this.wallet;
    }
    public void addWallet(int n)
    {
        this.wallet += n;
    }
    public void getInventorySize()
    {
        return this.inventoryList.size();
    }

    @Override
    public void displayMenu() {
        openInventory();
    }

    @Override
    public boolean handleInput(String newInput) {
        return !useItem(newInput);
    }
}