public class Task5 {
    public static void main(String[] args) {
        // 1. Print numbers 1-100 (for loop)
        System.out.println("=== Numbers 1 to 100 ===");
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
            if (i % 20 == 0) System.out.println(); 
        }
        System.out.println();

        // 2. Multiplication Table of 5 (for loop)
        System.out.println("=== Multiplication Table of 5 ===");
        int tableNum = 5;
        for (int i = 1; i <= 10; i++) {
            System.out.println(tableNum + " x " + i + " = " + (tableNum * i));
        }
        System.out.println();

        // 3. Even Numbers & Odd Numbers up to 20 (while loop)
        System.out.println("=== Even Numbers (1 to 20) ===");
        int ev = 1;
        while (ev <= 20) {
            if (ev % 2 == 0) {
                System.out.print(ev + " ");
            }
            ev++;
        }
        System.out.println("\n");

        System.out.println("=== Odd Numbers (1 to 20) ===");
        int od = 1;
        while (od <= 20) {
            if (od % 2 != 0) {
                System.out.print(od + " ");
            }
            od++;
        }
        System.out.println("\n");

        // 4. Sum of Numbers from 1 to 50 (do-while loop)
        System.out.println("=== Sum of Numbers (1 to 50) ===");
        int sum = 0;
        int count = 1;
        do {
            sum += count;
            count++;
        } while (count <= 50);
        System.out.println("Sum of 1 to 50 = " + sum);
    }
}