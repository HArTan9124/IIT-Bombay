/**
 * FactoryPattern - Java Practice
 * Understanding design patterns and data structures
 */
public class FactoryPattern {
    
    private String name;
    
    public FactoryPattern(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        FactoryPattern instance = new FactoryPattern("Test");
        instance.execute();
    }
}
