public class Task3 {
    public static void main(String[] args) {
        // 1. Simple Calculator 
        double a = 20.0;
        double b = 5.0;
        System.out.println("=== Simple Calculator ===");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
        System.out.println();

        // 2. Student Mark Calculator
        int math = 95, science = 90, english = 78;
        int total = math + science + english;
        double average = total / 3.0;
        
        System.out.println("=== Student Mark Calculator ===");
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        
        // Relational and Logical Operators
        boolean isPassed = (math >= 35) && (science >= 35) && (english >= 35);
        System.out.println("Passed All Subjects? " + isPassed);
        System.out.println();

        // 3. Area of Rectangle
        double length = 10.5;
        double width = 4.2;
        double rectangleArea = length * width;
        System.out.println("=== Area of Rectangle ===");
        System.out.println("Length: " + length + ", Width: " + width);
        System.out.println("Area: " + rectangleArea);
        System.out.println();

        // 4. Area of Circle
        double radius = 7.0;
        double circleArea = Math.PI * radius * radius;
        System.out.println("=== Area of Circle ===");
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + circleArea);
    }
}
