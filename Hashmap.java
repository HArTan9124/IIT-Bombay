/**
 * Hashmap - Java Practice
 * Understanding design patterns and data structures
 */
public class Hashmap {
    
    private String name;
    
    public Hashmap(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Hashmap instance = new Hashmap("Test");
        instance.execute();
    }
}
