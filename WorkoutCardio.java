// Cardio subclass
public class WorkoutCardio extends Exercise {
    public WorkoutCardio(String type, int duration) {
        super(type, duration);
        calculateCalories();
    }

    @Override
    public void calculateCalories() {
        caloriesBurned = duration * 8.5; // simple formula
    }
}