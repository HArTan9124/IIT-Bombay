/**
 * Arraylist - Java Practice
 * Understanding design patterns and data structures
 */
public class Arraylist {
    
    private String name;
    
    public Arraylist(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Arraylist instance = new Arraylist("Test");
        instance.execute();
    }
}
