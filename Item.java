public class Item {

    private String name;
    private int foodStat;
    private int bathStat;
    private int funStat;

    public Item(String name, int food, int bath, int fun)
    {
        this.name = name;
        this.foodStat = food;
        this.bathStat = bath;
        this.funStat = fun;
    }

    public String getName()
    {
        return this.name;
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