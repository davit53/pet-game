import java.util.Hashtable;

/**
 * The class to show Items (food, gifts and special items)
 * to give to the pet.
 * 
 * @author Dorty Makaloni
 */
public class Items {
    private final String[] foods = new String[5];
    private final String[] gifts = new String[5];
    private final String[] meds = new String[3];
    private final String[] insulins = new String[3];
    private final String[] melatonins = new String[3];

    private Hashtable<String, Integer> foodsTable;
    private Hashtable<String, Integer> giftsTable;
    private Hashtable<String, Integer> medsTable;
    private Hashtable<String, Integer> insulinsTable;
    private Hashtable<String, Integer> melatoninsTable;


    /**
     * This constructor initialises and sets up the foods, gifts
     * and their numerical values to the arrays and hashtables
     */
    public Items() {
        foods[0] = "Treat";
        foods[1] = "Nuts";
        foods[2] = "Fruit";
        foods[3] = "Fish";
        foods[4] = "Pet Food";

        gifts[0] = "Brush";
        gifts[1] = "Ball";
        gifts[2] = "Cushion";
        gifts[3] = "Chew Toy";
        gifts[4] = "Plush Toy";

        meds[0] = "Simple Medicine";
        meds[1] = "Average Medicine";
        meds[2] = "Strong Medicine";

        insulins[0] = "Simple Insulin";
        insulins[1] = "Moderate Insulin";
        insulins[2] = "Strong Insulin";

        melatonins[0] = "Simple Melatonin";
        melatonins[1] = "Moderate Melatonin";
        melatonins[2] = "Strong Melatonin";


        foodsTable = new Hashtable<>();
        giftsTable = new Hashtable<>();
        medsTable = new Hashtable<>();
        insulinsTable = new Hashtable<>();
        melatoninsTable = new Hashtable<>();

        // The values are 5, 10, 15, 20 and 25
        for (int i = 0; i < 5; i++) {
            int val = (i + 1) * 5;
            foodsTable.put(foods[i], val);
            giftsTable.put(gifts[i], val);
        }

        // The values are 15, 30 and 45
        for (int i = 0; i < 3; i++) {
            int val = (i + 1) * 15;
            medsTable.put(meds[i], val);
            insulinsTable.put(insulins[i], val);
            melatoninsTable.put(melatonins[i], val);

        }

    }

    /**
     * Gets the list of food items to feed the pet
     * 
     * @return food - the list of food items
     */
    public String[] getFoods() {
        return foods;
    }

    /**
     * Gets the list of gifts to give to the pet
     * 
     * @return gifts - the list of gifts
     */
    public String[] getGifts() {
        return gifts;
    }

    /**
     * Gets the medicine types to give to the pet
     * 
     * @return meds - the list of medicine types
     */
    public String[] getMeds() {
        return meds;
    }

    /**
     * Gets the insulin types to give to the pet
     * 
     * @return insulins - the list of insulin types
     */
    public String[] getInsulins() {
        return insulins;
    }

    /**
     * Gets the melatonin types to give to the pet
     * 
     * @return melatonins - the list of melatonin types
     */
    public String[] getMelatonins() {
        return melatonins;
    }

    /**
     * Gets the number of points that a specific food
     * item gives to increase fullness
     * 
     * @param food
     * @return the number of points the food item gives
     */
    public int getFoodValue(String food) {
        return foodsTable.get(food);
    }

    /**
     * Gets the number of points that a specific gift
     * gives to increase happiness
     * 
     * @param gift
     * @return the number of points the gift gives
     */
    public int getGiftValue(String gift) {
        return giftsTable.get(gift);
    }

    /**
     * Gets the number of points that a specific medicine
     * gives to increase pet1's special stat
     * 
     * @param med
     * @return the number of points the medicine gives
     */
    public int getMedValue(String med) {
        return medsTable.get(med);
    }

    /**
     * Gets the number of points that a specific insulin
     * gives to increase pet2's special stat
     * 
     * @param insulin
     * @return the number of points the insulin gives
     */
    public int getInsulinValue(String insulin) {
        return insulinsTable.get(insulin);
    }

    /**
     * Gets the number of points that a specific melatonin
     * gives to increase pet3's special stat
     * 
     * @param melatonin
     * @return the number of points the melatonin gives
     */
    public int getMelatoninValue(String melatonin) {
        return melatoninsTable.get(melatonin);
    }

}
