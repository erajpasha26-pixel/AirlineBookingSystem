package model;
import java.io.Serializable;
public class Passenger extends Person implements Serializable {
    private static final long serialVersionUID = 2L;

    // Additional attribute specific to Passenger
    private int age;
    // Constructor
    public Passenger(String name, String id, int age) {
        super(name, id); // Call parent constructor
        this.age = age;
    }
    // Getter and Setter
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    // Overriding abstract method - POLYMORPHISM
    @Override
    public void displayInfo() {
        System.out.println("=== Passenger Info ===");
        System.out.println("Name: " + getName());
        System.out.println("ID:   " + getId());
        System.out.println("Age:  " + age);
    }
    @Override
    public String toString() {
        return "Passenger{Name='" + getName() + "', ID='" + getId() + "', Age=" + age + "}";
    }
}
