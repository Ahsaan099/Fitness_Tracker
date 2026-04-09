// User class
public class User {
    private String name;
    private int age;
    private double weight;
    private String goal;

    public User(String name, int age, double weight, String goal) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.goal = goal;
    }

    // Getters and setters
    public String getName()
    { return name; }
    public int getAge() 
    { return age; }
    public double getWeight() 
    { return weight; }
    public String getGoal() 
    { return goal; }

    public void setName(String name)
    { this.name = name; }
    public void setAge(int age)
    { this.age = age; }
    public void setWeight(double weight) 
    { this.weight = weight; }
    public void setGoal(String goal) 
    { this.goal = goal; }

    @Override
    public String toString() {
        return "Name: " + name + "\nAge: " + age + "\nWeight: " + weight + "\nGoal: " + goal;
    }
}