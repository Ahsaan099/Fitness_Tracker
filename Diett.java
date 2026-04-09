// Diet class
public class Diett {
    private String foodItem;
    private double caloriesConsumed;

    public Diett(String foodItem, double caloriesConsumed) {
        this.foodItem = foodItem;
        this.caloriesConsumed = caloriesConsumed;
    }

    public String getFoodItem() { return foodItem; }
    public double getCaloriesConsumed() { return caloriesConsumed; }

    @Override
    public String toString() {
        return "Food: " + foodItem + " | Calories: " + caloriesConsumed;
    }
}