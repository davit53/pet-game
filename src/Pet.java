/**
 * Abstract class representing a pet with basic attributes like health, sleep,
 * fullness, and happiness.
 * This class serves as a base for specific pet types.
 * 
 * @author Elvis Thai
 */
public abstract class Pet {
    // basic pet attributes
    private String name;
    private String imgName;
    private int health;
    private int sleep;
    private int fullness;
    private int happiness;
    private int specialStat;
    private int type;

    private int score; // score for each pet

    // maximum stats for the pets
    private final int maxHealth;
    private final int maxSleep;
    private final int maxFullness;
    private final int maxHappiness;
    private final int maxSpecialStat;

    // different states a pet can be in
    private boolean isDead = false;
    private boolean isSleeping = false;
    private boolean isHungry = false;
    private boolean isAngry = false;

    private boolean hungerTriggeredHealthLoss = false;
    private boolean happinessTriggeredHealthLoss = false;
    private boolean specialTriggeredHealthLoss = false;

    // abstract methods that all pets will have
    public abstract void feed(String food);

    public abstract void giveGift(String gift);

    public abstract void visitVet();

    public abstract void play();

    public abstract void exercise();

    /**
     * Constructor to initialize a pet with a name and maximum stats.
     * 
     * @param name           The name of the pet.
     * @param imgName        The name of the png file to load.
     * @param maxHealth      The maximum health the pet can have.
     * @param maxSleep       The maximum sleep the pet can have.
     * @param maxFullness    The maximum fullness the pet can have.
     * @param maxHappiness   The maximum happiness the pet can have.
     * @param maxSpecialStat The maximum effect the pet's special stat can have
     * @param type           The type of pet (1, 2, or 3)
     */
    public Pet(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness,
            int maxSpecialStat, int type, int score) {
        // initialize instance var depending on parameters
        this.name = name;
        this.imgName = imgName;
        this.type = type;
        this.maxHealth = maxHealth;
        this.maxSleep = maxSleep;
        this.maxFullness = maxFullness;
        this.maxHappiness = maxHappiness;
        this.maxSpecialStat = maxSpecialStat;
        this.health = maxHealth;
        this.sleep = maxSleep;
        this.fullness = maxFullness;
        this.happiness = maxHappiness;
        this.specialStat = maxSpecialStat;
        this.score = 0; // initialize score to zero since each pet will start with zero score
    }

    // getter methods

    /**
     * Returns the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the score of the pet.
     * 
     * @return The score of the pet.
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the name of the image file of the pet.
     * 
     * @return The png name of the pet sprite.
     */
    public String getSprite() {
        return imgName;
    }

    /**
     * Returns the current health of the pet.
     * 
     * @return The health of the pet.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Returns the current status of the pet's special stat (if applicable).
     * 
     * @return The special stat of the pet.
     */
    public int getSpecialStat() {
        return specialStat;
    }

    /**
     * Returns the current happiness level of the pet.
     * 
     * @return The happiness of the pet.
     */
    public int getHappiness() {
        return happiness;
    }

    /**
     * Returns the current fullness level of the pet.
     * 
     * @return The fullness of the pet.
     */
    public int getFullness() {
        return fullness;
    }

    /**
     * Returns the current sleep level of the pet.
     * 
     * @return The sleep of the pet.
     */
    public int getSleep() {
        return sleep;
    }

    /**
     * Returns the type of the pet.
     * 
     * @return The type of the pet.
     */
    public int getType() {
        return type;
    }

    /**
     * Returns the maximum health of the pet.
     * 
     * @return The maximum health of the pet.
     */
    public int getMaxHealth() {
        return maxHealth;
    }

    /**
     * Returns the maximum sleep of the pet.
     * 
     * @return The maximum sleep of the pet.
     */
    public int getMaxSleep() {
        return maxSleep;
    }

    /**
     * Returns the maximum fullness of the pet.
     * 
     * @return The maximum fullness of the pet.
     */
    public int getMaxFullness() {
        return maxFullness;
    }

    /**
     * Returns the maximum happiness of the pet.
     * 
     * @return The maximum happiness of the pet.
     */
    public int getMaxHappiness() {
        return maxHappiness;
    }

    /**
     * Returns the maximum special stat of the pet.
     * 
     * @return The maximum special stat of the pet.
     */
    public int getMaxSpecialStat() {
        return maxSpecialStat;
    }

    // setter methods

    /**
     * Sets the name of the pet.
     * 
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the score of the pet.
     * 
     * @param score The new score of the pet.
     */
    public void setName(int score) {
        this.score = score;
    }

    /**
     * Sets the name of the pet sprite image to change sprites.
     * 
     * @param imgName The new name of the png file.
     */
    public void setSprite(String imgName) {
        this.imgName = imgName;
    }

    /**
     * Sets the health of the pet.
     * The value is clamped between 0 and the pet's maximum health.
     * 
     * @param health The new health value.
     */
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(health, maxHealth));
    }

    /**
     * Sets the special stat of the pet.
     * The value is clamped between 0 and the pet's maximum special stat.
     * 
     * @param specialStat The new special stat value.
     */
    public void setSpecialStat(int specialStat) {
        this.specialStat = Math.max(0, Math.min(specialStat, maxSpecialStat));
    }

    /**
     * Sets the happiness level of the pet.
     * The value is clamped between 0 and the pet's maximum happiness.
     * 
     * @param happiness The new happiness level.
     */
    public void setHappiness(int happiness) {
        this.happiness = Math.max(0, Math.min(happiness, maxHappiness));
    }

    /**
     * Sets the fullness level of the pet.
     * The value is clamped between 0 and the pet's maximum fullness.
     * 
     * @param fullness The new fullness level.
     */
    public void setFullness(int fullness) {
        this.fullness = Math.max(0, Math.min(fullness, maxFullness));
    }

    /**
     * Sets the sleep level of the pet.
     * The value is clamped between 0 and the pet's maximum sleep.
     * 
     * @param sleep The new sleep level.
     */
    public void setSleep(int sleep) {
        this.sleep = Math.max(0, Math.min(sleep, maxSleep));
    }

    /**
     * Sets the sleep level of the pet.
     * The value is clamped between 0 and the pet's maximum sleep.
     * 
     * @param isSleeping The new sleep level.
     */
    public void setSleeping(boolean isSleeping) {
        this.isSleeping = isSleeping;
    }

    /**
     * Sets the type of the pet.
     * 
     * @param type The type of the pet.
     */
    public void setType(int type) {
        this.type = type;
    }

    /**
     * Sets the score of the pet.
     * 
     * @param score The score of the pet.
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Updates the pet's state based on its current stats.
     * This method checks if the pet is hungry, sleeping, angry, or dead.
     * The state flags are updated accordingly.
     */
    public void updateState() {
        // update health
        if (health <= 0) {
            isDead = true;
        } else {
            isDead = false; // If health > 0, pet is not dead
        }

        // update sleep
        if (sleep == 0) {
            if (!isDead) {
                health -= 10; // health penalty if sleep reaches zero
                isSleeping = true;
            }
        }

        // update fullness
        if (fullness == 0) {
            isHungry = true;

            if (!happinessTriggeredHealthLoss) {
                happiness -= 5;
                happinessTriggeredHealthLoss = true;
            }

            if (!hungerTriggeredHealthLoss) {
                health -= 5;
                hungerTriggeredHealthLoss = true;
            }
        } else {
            isHungry = false;
            hungerTriggeredHealthLoss = false;
        }
        // update happiness
        if (happiness == 0) {
            isAngry = true;
        } else {
            isAngry = false;
        }

        // if special stat is zero
        if (specialStat == 0) {
            if (!specialTriggeredHealthLoss) {
                health -= 10;
                specialTriggeredHealthLoss = true;
            }
        } else {
            specialTriggeredHealthLoss = false;
        }
    }

    /**
     * Returns whether the pet is dead.
     * 
     * @return True if the pet is dead, otherwise false.
     */
    public boolean isDead() {
        return isDead;
    }

    /**
     * Returns whether the pet is sleeping.
     * 
     * @return True if the pet is sleeping, otherwise false.
     */
    public boolean isSleeping() {
        return isSleeping;
    }

    /**
     * Returns whether the pet is hungry.
     * 
     * @return True if the pet is hungry, otherwise false.
     */
    public boolean isHungry() {
        return isHungry;
    }

    /**
     * Returns whether the pet is angry.
     * 
     * @return True if the pet is angry, otherwise false.
     */
    public boolean isAngry() {
        return isAngry;
    }
}
