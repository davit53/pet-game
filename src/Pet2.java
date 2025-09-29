/**
 * Pet2 class represents a specific pet, "Anotchi", with defined attributes.
 * This pet needs 4 hours of sleep, requires lots of food, has normal health,
 * and is diabetic.
 * 
 * @author Elvis Thai
 * @author Dorty Makaloni
 */
public class Pet2 extends Pet {

    private Items items;

    /**
     * Constructor to initialize Pet2 with specific attributes.
     * Pet2 has predefined stats for health, sleep, fullness, happiness, and special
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
     * @param score          The score of the game
     */
    public Pet2(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness,
            int maxSpecialStat, int type, int score) {
        // Create Pet2 based on set attributes
        super(name, imgName, 100, 50, 130, 100, 80, 2, 0);
        this.items = new Items();
    }

    /**
     * Pet2-specific behavior for feeding. Since Pet2 requires lots of food,
     * overfeeding will cause a decrease in happiness.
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
     * Plays with the pet, increasing happiness but decreasing sleep and fullness.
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
     * @param gift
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
     * Gives this pet its insulin for diabetes,
     * which increases its special stat
     * 
     * @param insulin
     */
    public void giveInsulin(String insulin) {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot take its insulin.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot take its insulin.");
            return;
        } else if (isAngry()) {
            System.out.println("The pet is too angry to take its insulin!");
            return;
        }

        if (getSpecialStat() + items.getInsulinValue(insulin) > getMaxSpecialStat())
            setSpecialStat(getMaxSpecialStat());
        else
            setSpecialStat(getSpecialStat() + items.getInsulinValue(insulin));
    }
}
