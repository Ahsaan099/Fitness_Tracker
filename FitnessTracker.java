// FitnessTracker class
import java.io.*;
import java.util.*;

public class FitnessTracker {
    private User user;
    private List<Exercise> workouts;
    private List<Diett> diets;

    public FitnessTracker(User user) {
        this.user = user;
        this.workouts = new ArrayList<>();
        this.diets = new ArrayList<>();
    }

    public void addWorkout(Exercise w) {
        workouts.add(w);
    }

    public void addDiet(Diett d) {
        diets.add(d);
    }

    public String viewProgress() {
                double totalBurned = 0, totalConsumed = 0;
                StringBuilder sb = new StringBuilder();
                sb.append("User: ").append(user.getName()).append(" (age ").append(user.getAge()).append(")\n");
                sb.append("Workouts:\n");
                for (Exercise e : workouts) {
                        sb.append("- ").append(e.getType()).append(" ").append(e.getDuration())
                            .append("m | ").append(e.getCaloriesBurned()).append(" cal\n");
                        totalBurned += e.getCaloriesBurned();
                }
                sb.append("Diet:\n");
                for (Diett d : diets) {
                        sb.append("- ").append(d.getFoodItem()).append(" | ")
                            .append(d.getCaloriesConsumed()).append(" cal\n");
                        totalConsumed += d.getCaloriesConsumed();
                }
                sb.append("Totals: Burned=").append(totalBurned).append(" cal, Consumed=")
                    .append(totalConsumed).append(" cal, Net=").append(totalConsumed - totalBurned).append(" cal\n");
                return sb.toString();
    }

    public void saveData() {
        try (FileWriter fw = new FileWriter("fitness_data.txt")) {
            fw.write(viewProgress());
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    public static String loadData() {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("fitness_data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
        } catch (IOException e) {
            sb.append("No saved data found.");
        }
        return sb.toString();
    }
}