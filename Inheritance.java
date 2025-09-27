/**
 * Inheritance - Java Practice
 * Understanding design patterns and data structures
 */
public class Inheritance {
    
    private String name;
    
    public Inheritance(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Inheritance instance = new Inheritance("Test");
        instance.execute();
    }
}
