/**
 * Lambdas - Java Practice
 * Understanding design patterns and data structures
 */
public class Lambdas {
    
    private String name;
    
    public Lambdas(String name) {
        this.name = name;
    }
    
    public void execute() {
        System.out.println("Executing: " + this.name);
    }
    
    public static void main(String[] args) {
        Lambdas instance = new Lambdas("Test");
        instance.execute();
    }
}
