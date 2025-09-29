/**
 * Represents the pet "Achiatchi" from the Spriters-Resource website.
 * Attributes:
 * - Needs 8 hours of sleep
 * - Requires a normal amount of food but has less health
 * - Schizophrenic behavior (can be implemented with special interactions)
 *
 * @author Elvis Thai
 * @author Dorty Makaloni
 */
public class Pet1 extends Pet {

    private Items items;

    /**
     * Creates a new instance of Pet1 with predefined attributes.
     *
     * @param name           The pet's name.
     * @param imgName        The image filename for the pet.
     * @param maxHealth      Maximum health of the pet.
     * @param maxSleep       Maximum sleep value.
     * @param maxFullness    Maximum food level.
     * @param maxHappiness   Maximum happiness level.
     * @param maxSpecialStat Special stat related to the pet.
     * @param type           Type of pet.
     * @param score          The score of the game
     */
    public Pet1(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness,
            int maxSpecialStat, int type, int score) {
        // Create Pet1 based on set attributes
        super(name, imgName, 70, 100, 100, 100, 100, 1, 0);
        this.items = new Items();
    }

    /**
     * Feeds the pet, increasing fullness but decreasing happiness if overfed.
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
     * Gives this pet its medicine for schizophrenia,
     * which increases its special stat
     * 
     * @param med
     */
    public void giveMed(String med) {
        if (isDead()) {
            System.out.println("The pet is dead. It cannot take its medicine.");
            return;
        } else if (isSleeping()) {
            System.out.println("The pet is sleeping. It cannot take its medicine.");
            return;
        } else if (isAngry()) {
            System.out.println("The pet is too angry to take its medicine!");
            return;
        }

        if (getSpecialStat() + items.getMedValue(med) > getMaxSpecialStat())
            setSpecialStat(getMaxSpecialStat());
        else
            setSpecialStat(getSpecialStat() + items.getMedValue(med));

    }

}
