public class Item {

    private String name;
    private int cost;
    private int foodStat;
    private int bathStat;
    private int funStat;

    public Item(String name, int cost, int food, int bath, int fun)
    {
        this.name = name;
        this.cost = cost;
        this.foodStat = food;
        this.bathStat = bath;
        this.funStat = fun;
    }

    public String getName()
    {
        return this.name;
    }
    public int getCost()
    {
        return this.cost;
    }
    public int getFoodStat()
    {
        return this.foodStat;
    }
    public int getBathStat()
    {
        return this.bathStat;
    }
    public int getFunStat()
    {
        return this.funStat;
    }
}