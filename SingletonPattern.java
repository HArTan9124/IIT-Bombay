/**
 * SingletonPattern - Java Practice
 * Understanding design patterns and data structures
 */
public class SingletonPattern {
    
    private String name;
    
    public SingletonPattern(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        SingletonPattern instance = new SingletonPattern("Test");
        instance.execute();
    }
}
