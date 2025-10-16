public class Task3 {
    public static void main(String[] args) {
        int n = 10; // example value for Fibonacci sequence
        System.out.println("Fibonacci of " + n + " = " + fib(n));
    }

    // Recursive method to calculate the nth Fibonacci number
    public static int fib(int n) {
        if (n <= 0) // base case: Fibonacci(0) = 0
            return 0;
        else if (n == 1) // base case: Fibonacci(1) = 1
            return 1;
        else
            // recursive case: sum of the two previous Fibonacci numbers
            return fib(n - 1) + fib(n - 2);
    }
}
/*what is the time complexity of this algorithm and why?
 The time complexity of this algorithm is O(2^n), and this is because each call to
 fib(n) makes 2 calls for (fib(n-1) and fib(n-2)).
*/