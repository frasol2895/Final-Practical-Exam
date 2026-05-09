/*
 * Name: Frank Solomon
 * Date: 05/09/2026
 * Assignment: SDC230 Final Practical Exam
 * Description: Class used to retrieve and process 5 unique integer values.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Unique {
    private ArrayList<Integer> numbers;
    private Scanner input;

    public Unique() {
        numbers = new ArrayList<Integer>();
        input = new Scanner(System.in);
    }

public void getNumbers() {
    while (numbers.size() < 5) {
        try {
            System.out.print("Please enter an integer value: ");
            int value = Integer.parseInt(input.nextLine());

            if (value < 0 || value > 100) {
                throw new Exception("You must enter a value between 0 and 100, inclusive.");
            }

            if (!numbers.contains(value)) {
                numbers.add(value);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

    public void printNumbers() {
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    public int getLargest() {
        int largest = numbers.get(0);

        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public int getSmallest() {
        int smallest = numbers.get(0);

        for (int number : numbers) {
            if (number < smallest) {
                smallest = number;
            }
        }

        return smallest;
    }

    public int getSum() {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    public int getAverage() {
        return getSum() / numbers.size();
    }

    public int divideLastByFirst() {
        int first = numbers.get(0);
        int last = numbers.get(numbers.size() - 1);

        return last / first;
    }
}