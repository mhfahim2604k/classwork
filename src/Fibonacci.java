import java.util.Scanner;

public class Fibonacci {
    // Recursive method to compute the nth Fibonacci number
    public static long fib(int n) {
        if (n < 2) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter how many Fibonacci numbers to print: ");
        int n = scanner.nextInt();

        System.out.print("First " + n + " Fibonacci numbers: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + (i < n - 1 ? ", " : ""));
        }
        System.out.println();
    }
}
