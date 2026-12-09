public class Shop implements InputTaker {

    private Item[] fullItemList = 
    {
        new Item("Apple", 20, 3, 0, 0),
        new Item("Orange Juice", 15, 2, 0, 1),
        new Item("Soap", 20, 0, 5, 0),
        new Item("Toothpaste", 15, 1, 3, -1),
        new Item("Camera", 30, 0, 0, 8),
        new Item("Ball", 15, -1, -1, 5)
    };

    public static Shop reference;
    public Shop()
    {
        reference = this;
    }

    private void openShop()
    {
        System.out.println("Wallet: " + Inventory.reference.getWallet() + " coins");

        for (int i = 0; i < fullItemList.length; i ++)
        {
            System.out.println((i + 1) + ". " + fullItemList[i].getName() + " (" 
                + fullItemList[i].getFoodStat() + " Food, " + fullItemList[i].getBathStat() + " Bath, "
                + fullItemList[i].getFunStat() + " Fun) " + fullItemList[i].getCost() + " coins");
        }
    }

    private boolean buyItem(String input)
    {
        if (Inventory.reference.getInventorySize() >= 5)
        {
            System.out.println("Inventory full. You can only have 5 items.");
            return false;
        }
        else 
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
            
            if (choice < 0 || choice >= fullItemList.length)
            {
                System.out.println("Invalid selection.");
                return false;
            }
            Item item = fullItemList[choice];

            if (Inventory.reference.getWallet() >= item.getCost())
            {
                Inventory.reference.addWallet(-item.getCost());
                Inventory.reference.addToInventory(item);
                System.out.println("Successfully purchased " + item.getName() + ".");
                return true;
            }
            else
            {
                System.out.println("Not enough coins.");
                return false;
            }
        }
    }

    @Override
    public void displayMenu() {
        openShop();
    }

    @Override
    public boolean handleInput(String newInput) {
        return !buyItem(newInput);
    }
}