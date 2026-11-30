/*you  are given a number (eg - 2019), convert it into a String of english like
“two zero one nine”. Use a recursive function to solve this problem.
NOTE - The digits of the number will only be in the range 0-9 and the last digit of a number
can’t be 0.*/

public class ques2 {

    static String digits[] = {
        "zero", "one", "two", "three", "four",
        "five", "six", "seven", "eight", "nine"
    };

    public static void printNumber(int n) {

        // Base case
        if (n == 0) {
            return;
        }

        // Get the last digit
        int lastdigit = n % 10;

        // Recursive call
        printNumber(n / 10);

        // Print the English word
        System.out.print(digits[lastdigit] + " ");
    }

    public static void main(String args[]) {

        int n = 2019;

        printNumber(n);
    }
}
