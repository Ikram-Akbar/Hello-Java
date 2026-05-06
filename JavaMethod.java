public class JavaMethod {
    public static void main(String[] args) {
        // Calling the method
        greet("Alice");
        greet("Bob");
    }

    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }
}
