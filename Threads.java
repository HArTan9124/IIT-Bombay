/**
 * Threads - Java Practice
 * Understanding design patterns and data structures
 */
public class Threads {
    
    private String name;
    
    public Threads(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Threads instance = new Threads("Test");
        instance.execute();
    }
}
