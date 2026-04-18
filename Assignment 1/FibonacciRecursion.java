public class FibonacciRecursion {

    // Recursive function
    static int fibonacci(int n) {

        // Edge case: negative number
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci is not defined for negative numbers");
        }

        // Base cases
        if (n == 0) return 0;
        if (n == 1) return 1;

        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 5;

        try {
            int result = fibonacci(n);
            System.out.println("Fibonacci number at position " + n + " is: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}