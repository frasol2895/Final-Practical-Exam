/*
 * Name: Frank Solomon
 * Date: 05/09/2026
 * Assignment: SDC230 Final Practical Exam
 * Description: Main application class for the Final Practical Exam.
 */

public class App {
    public static void main(String[] args) {
        System.out.println("Frank Solomon - Final Practical Exam");
        System.out.println();

        Unique unique = new Unique();

        unique.getNumbers();

        System.out.println("Unique Values Entered:");
        unique.printNumbers();

        System.out.println("Min Value Entered: " + unique.getSmallest());
        System.out.println("Max Value Entered: " + unique.getLargest());
        System.out.println("Sum of Values Entered: " + unique.getSum());
        System.out.println("Average of Values Entered: " + unique.getAverage());

        try {
            System.out.println("Last Value Divided by First Value: " + unique.divideLastByFirst());
        } catch (ArithmeticException e) {
            System.out.println(e);
        }

        System.out.println("All processing completed!");
    }
}