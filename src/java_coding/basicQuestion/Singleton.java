package java_coding.basicQuestion;

// Singleton class in Java
public class Singleton {

    // Step 1: Create a private static instance of the class
    private static Singleton singleInstance;

    // Step 2: Make the constructor private so no other class can instantiate it
    private Singleton() {
        System.out.println("Singleton instance created!");
    }

    // Step 3: Provide a public static method to get the instance
    public static Singleton getInstance() {
        if (singleInstance == null) {
            singleInstance = new Singleton();
        }
        return singleInstance;
    }

    // Example method
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }

    // Main method to test
    public static void main(String[] args) {
        // Only one instance will be created
        Singleton obj1 = Singleton.getInstance();
        obj1.showMessage();

        Singleton obj2 = Singleton.getInstance();
        obj2.showMessage();

        // Both obj1 and obj2 point to the same instance
        System.out.println("Are both objects same? " + (obj1 == obj2));
    }
}

