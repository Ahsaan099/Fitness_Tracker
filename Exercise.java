// Exercise parent
public abstract class Exercise {
    protected String type;
    protected int duration; 
    protected double caloriesBurned;

    public Exercise(String type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    public abstract void calculateCalories();

    public double getCaloriesBurned() { return caloriesBurned; }
    public String getType() { return type; }
    public int getDuration() { return duration; }

    @Override
    public String toString() {
        return type + " | Duration: " + duration + " mins | Calories Burned: " + caloriesBurned;
    }
}