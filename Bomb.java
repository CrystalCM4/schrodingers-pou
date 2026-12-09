import java.util.Random;

public class Bomb implements InputTaker {

    private Random random = new Random();

    private float explodeTimer = random.nextInt(11) + 10;
    private float spawnTimer = random.nextInt(11) + 5;
    private boolean active;
    private String[] wordList = 
    {
        "pou",
        "schrodinger",
        "/summon fireball ~ ~ ~ {ExplosionPower:2}",
        "execute at @e[type = player] run summon tnt",
        "nuclear reaction",
        "oppenheimer",
        "cut the green wire",
        "cut the red wire",
        "cut the yellow wire",
        "cut the chartreuse wire",
        "3.14159265358979"
    };
    private String chosenWord = wordList[random.nextInt(wordList.length)];

    public static Bomb reference;
    public Bomb()
    {
        reference = this;
    }


    public void tick(float deltaTime)
    {
        if (active) explodeTimer -= deltaTime;
        else spawnTimer -= deltaTime;

        if (!active && spawnTimer <= 0)
        {
            active = true;
            chosenWord = wordList[random.nextInt(wordList.length)];
            explodeTimer = random.nextInt(31) + 30;
        }
    }

    public boolean defuseBomb(String input)
    {
        if (input.equals(chosenWord))
        {
            active = false;
            spawnTimer = random.nextInt(11) + 5;
            return true;
        }

        return false;
    }

    public float getExplodeTimer()
    {
        return this.explodeTimer;
    }
    public float getSpawnTimer()
    {
        return this.spawnTimer;
    }
    public String getWord()
    {
        return this.chosenWord;
    }

    
    @Override
    public void displayMenu() {
        System.out.println("Bomb");
    }

    @Override
    public boolean handleInput(String newInput)
    {
        return defuseBomb(newInput);
    }
    
}