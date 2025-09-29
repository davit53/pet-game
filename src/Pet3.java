/**
 * Pet3 class represents a specific pet, "Ginjirotchi", with defined attributes.
 * This pet needs 6 hours of sleep, requires less food, and has lots of health.
 * 
 * @author Elvis Thai
 * @author Dorty Makaloni
 */
public class Pet3 extends Pet {

    private Items items;

    /**
     * Constructor to initialize Pet3 with specific attributes.
     * Pet3 has predefined stats for health, sleep, fullness, happiness, and special
     * stat.
     * 
     * @param name           The name of the pet.
     * @param imgName        The name of the image file to load.
     * @param maxHealth      The maximum health the pet can have.
     * @param maxSleep       The maximum sleep the pet can have.
     * @param maxFullness    The maximum fullness the pet can have.
     * @param maxHappiness   The maximum happiness the pet can have.
     * @param maxSpecialStat The maximum special stat the pet can have.
     * @param type           The type of pet (1, 2, or 3)
     * @param score          the score of the game
     */
    public Pet3(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness,
            int maxSpecialStat, int type, int score) {
        // constructor for pet 3 based on its attributes
        super(name, imgName, 130, 80, 70, 100, 100, 3, 0);
        this.items = new Items();
    }

    /**
     * Pet3-specific behavior for feeding. Since Pet3 requires less food, it has
     * different feeding behavior.
     * 
     * @param food
     */
    public void feed(String food) {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot be fed.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot be fed");
            return;
        } else if (isAngry()) {
            System.out.println("The pet is too angry to eat!");
            return;
        }

        if (getFullness() == getMaxFullness()) {
            System.out.println("The pet is full.");
            setHappiness(getHappiness() - 5); // Overfeeding reduces happiness
            return;
        }

        if (getFullness() + items.getFoodValue(food) > getMaxFullness())
            setFullness(getMaxFullness());
        else
            setFullness(getFullness() + items.getFoodValue(food));

    }

    /**
     * Plays with the pet, increasing happiness.
     */
    public void play() {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot play.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot play.");
            return;
        }

        if (getHappiness() + 15 > getMaxHappiness())
            setHappiness(getMaxHappiness());
        else
            setHappiness(getMaxHappiness() + 15);
    }

    /**
     * Gives a gift to the pet, increasing happiness.
     * 
     * @param gift the gift given to the pet
     */
    public void giveGift(String gift) {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot receive gifts.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot receive gifts.");
            return;
        }

        if (getHappiness() + items.getGiftValue(gift) > getMaxHappiness())
            setHappiness(getMaxHappiness());
        else
            setHappiness(getHappiness() + items.getGiftValue(gift));
    }

    /**
     * Takes the pet to the vet, increasing health.
     */
    public void visitVet() {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot visit the vet.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot visit the vet.");
            return;
        } else if (isAngry()) {
            System.out.println("The pet is too angry to visit the vet!");
            return;
        }

        if (getHealth() + 30 > getMaxHealth()) {
            setHealth(getMaxHealth());
        } else
            setHealth(getHealth() + 30);
    }

    /**
     * Exercises the pet, increasing health, but decreasing sleep and fullness.
     */
    public void exercise() {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot be fed.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot be fed");
            return;
        } else if (isAngry()) {
            System.out.println("The pet is too angry to eat!");
            return;
        }

        // Decrease sleep
        if (getSleep() - 10 < 0)
            setSleep(0);
        else
            setSleep(getSleep() - 10);

        // Decrease fullness
        if (getFullness() - 10 < 0)
            setFullness(0);
        else
            setFullness(getFullness() - 10);

        // Increase health
        if (getHealth() + 10 > getMaxHealth())
            setHealth(getMaxHealth());
        else
            setHealth(getHealth() + 10);
    }

        /**
     * Gives this pet its melatonin for insomnia
     * which increases its special stat
     * @param melatonin
     */
    public void giveMelatonin(String melatonin) {
        if (isDead()){
            System.out.println("The pet is dead. It cannot take melatonin.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot take melatonin.");
            return;
        } else if (isAngry()) {
            System.out.println("The pet is too angry to take its melatonin!");
            return;            
        }

        if (getSpecialStat() + items.getMelatoninValue(melatonin) > getMaxSpecialStat())
            setSpecialStat(getMaxSpecialStat());
        else
            setSpecialStat(getSpecialStat() + items.getMelatoninValue(melatonin));
    }

}
