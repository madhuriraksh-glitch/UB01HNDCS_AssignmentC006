public class Task7 {
    public static void main(String[] args) {
        // 1. Student Marks
        
        int[] studentMarks = {78, 85, 92, 64, 88};
        System.out.println("====== Student Marks ======");
        for (int i = 0; i < studentMarks.length; i++) {
            System.out.println("Student " + (i + 1) + " Mark: " + studentMarks[i]);
        }
        System.out.println();

        // 2. Employee Salaries & Calculate Average
       
        double[] salaries = {45000.0, 52000.0, 61000.0, 48000.0, 55000.0};
        double salarySum = 0;
        System.out.println("====== Employee Salaries ======");
        for (double salary : salaries) {
            System.out.println("Salary: $" + salary);
            salarySum += salary;
        }
        double avgSalary = salarySum / salaries.length;
        System.out.println("Average Salary: $" + avgSalary);
        System.out.println();

        // 3. Monthly Sales & Find Highest Value
        
        double[] monthlySales = {1200.50, 1850.00, 2100.75, 1750.25, 2900.00, 2400.00};
        double highestSales = monthlySales[0];

        System.out.println("====== Monthly Sales ======");
        for (int i = 0; i < monthlySales.length; i++) {
            System.out.println("Month " + (i + 1) + " Sales: $" + monthlySales[i]);
            if (monthlySales[i] > highestSales) {
                highestSales = monthlySales[i];
            }
        }
        System.out.println("Highest Monthly Sale: $" + highestSales);
    }
}
