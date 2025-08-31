/**
 * Polymorphism - Java Practice
 * Understanding design patterns and data structures
 */
public class Polymorphism {
    
    private String name;
    
    public Polymorphism(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Polymorphism instance = new Polymorphism("Test");
        instance.execute();
    }
}
