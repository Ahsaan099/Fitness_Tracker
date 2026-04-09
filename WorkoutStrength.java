// Strength subclass
public class WorkoutStrength extends Exercise {
    public WorkoutStrength(String type, int duration) {
        super(type, duration);
        calculateCalories();
    }

    @Override
    public void calculateCalories() {
        caloriesBurned = duration * 5.0; // simple formula
    }
}