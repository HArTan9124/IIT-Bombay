/**
 * Interfaces - Java Practice
 * Understanding design patterns and data structures
 */
public class Interfaces {
    
    private String name;
    
    public Interfaces(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Interfaces instance = new Interfaces("Test");
        instance.execute();
    }
}
