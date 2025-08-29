/**
 * Streams - Java Practice
 * Understanding design patterns and data structures
 */
public class Streams {
    
    private String name;
    
    public Streams(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Streams instance = new Streams("Test");
        instance.execute();
    }
}
