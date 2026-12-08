import java.util.Random;

public class Pet {
    
    private int hunger;
    private int cleanliness;
    private int happiness;
    private int petAmount;
    private boolean petting;

    private float hungerTimer;
    private float cleanlinessTimer;
    private float happinessTimer;
    private float tickTime = 5f;

    private Random random = new Random();

    public void tick(float deltaTime)
    {
        hungerTimer += deltaTime;
        cleanlinessTimer += deltaTime;
        happinessTimer += deltaTime;

        if (hungerTimer >= tickTime)
        {
            hunger -= random.nextInt(6);
            hungerTimer -= tickTime;
        }

        if (cleanlinessTimer >= tickTime)
        {
            cleanliness -= random.nextInt(6);
            cleanlinessTimer -= tickTime;
        }

        if (happinessTimer >= tickTime)
        {
            happiness -= random.nextInt(6);
            happinessTimer -= tickTime;
        }
    }

    public int petPet()
    {
        if (!petting)
        {
            petAmount = random.nextInt(4);
            petting = true;
        }
        else 
        {
            petAmount --;
        }
        
        if (petAmount <= 0)
        {
            petting = false;
            return random.nextInt(20) + 1;
        }
        else return 0;
    }

    public int getHunger()
    {
        return this.hunger;
    }
    public int getCleanliness()
    {
        return this.cleanliness;
    }
    public int getHappiness()
    {
        return this.happiness;
    }
    public void setHunger(int n)
    {
        this.hunger = n;
    }
    public void setCleanliness(int n)
    {
        this.cleanliness = n;
    }
    public void setHappiness(int n)
    {
        this.happiness = n;
    }
}