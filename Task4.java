public class Task4 {
    public static void main(String[] args) {
        // 1. Pass or Fail & Student Grade (if, if-else, nested if)
        int mark = 82;
        System.out.println("=== Pass or Fail & Grade System ===");
        if (mark >= 50) {
            System.out.println("Result: PASS");
            if (mark >= 75) {
                System.out.println("Grade: Distinction");
            } else if (mark >= 65) {
                System.out.println("Grade: Credit");
            } else {
                System.out.println("Grade: Pass");
            }
        } else {
            System.out.println("Result: FAIL");
        }
        System.out.println();

        // 2. Largest Number
        int a = 25, b = 42, c = 18;
        System.out.println("=== Largest Number ===");
        if (a >= b && a >= c) {
            System.out.println("Largest Number is: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest Number is: " + b);
        } else {
            System.out.println("Largest Number is: " + c);
        }
        System.out.println();

        // 3. Voting Eligibility
        int age = 20;
        System.out.println("=== Voting Eligibility ===");
        if (age >= 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }
        System.out.println();

        // 4. Day of Week using Switch
        int dayNumber = 3;
        System.out.println("=== Day of Week ===");
        switch (dayNumber) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid day number."); break;
        }
    }
}