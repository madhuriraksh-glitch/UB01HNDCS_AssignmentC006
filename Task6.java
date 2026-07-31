public class Task6 {

    // Addition Method
    public static double add(double a, double b) {
        return a + b;
    }

    // Multiplication Method
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Greeting Method
    public static void greetUser(String name) {
        System.out.println("Hello, " + name + "! Welcome to Java Programming.");
    }

    // Largest Number Method
    public static int findLargest(int n1, int n2, int n3) {
        if (n1 >= n2 && n1 >= n3) return n1;
        else if (n2 >= n1 && n2 >= n3) return n2;
        else return n3;
    }

    // Area Calculation Method (Circle)
    public static double calculateCircleArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        System.out.println("=== Task 6 Methods Demo ===");
        
        // Greeting
        greetUser("Student");

        // Addition & Multiplication
        System.out.println("Addition (12.5 + 7.5): " + add(12.5, 7.5));
        System.out.println("Multiplication (4 * 6): " + multiply(4, 6));

        // Largest Number
        System.out.println("Largest of (45, 89, 23): " + findLargest(45, 89, 23));

        // Area Calculation
        System.out.println("Area of Circle (Radius 5): " + calculateCircleArea(5.0));
    }
}
