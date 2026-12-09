public class Shop implements InputTaker {

    private Item[] fullItemList = 
    {
        new Item("Apple", 20, 3, 0, 0),
        new Item("Orange Juice", 15, 2, 0, 1),
        new Item("Soap", 20, 0, 5, 0),
        new Item("Toothpaste", 15, 1, 3, -1),
        new Item("Camera", 30, 0, 0, 8)
        new Item("Ball", 15, -1, -1, 5)
    };

    private InventoryMenu inventory;

    private void openShop()
    {
        for (int i = 0; i < fullItemList.length; i ++)
        {
            int itemNum = i + 1;
            //print itemNum + ". " + fullItemList[i].getName() + " (+" 
            //+ fullItemList[i].getFoodStat() + " Food, " + fullItemList[i].getBathStat() + " Bath, "
            //+ fullItemList[i].getFunStat() + " Fun) " + fullItemList[i].getCost() + " coins";
        }
    }

    private void closeShop()
    {

    }

    private void buyItem(String input)
    {
        int choice = Integer.parseInt(input) - 1;
        
        if (choice < 0 || choice >= fullItemList.length) return;
        Item item = fullItemList[choice];

        if (inventory.getWallet() >= item.getCost)
        {
            inventory.addWallet(-item.getCost());
            inventory.addToInventory(item);
            //print "Successfully purchased " + item.getName() + ".";
        }
        else
        {
            //print "Not enough coins."
        }
    }
    
    @Override
    public void displayMenu() {
        System.out.println("Shop");
    }

    @Override
    public boolean handleInput(String newInput) {
        return false;
    }
}