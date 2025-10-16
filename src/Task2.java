public class Task2 {
    public static void main(String[] args) {
        // Example: find the greatest common divisor (GCD) of 48 and 18
        System.out.println(gcd(48, 18));
    }

    // Recursive method to find the GCD of two numbers using subtraction
    public static int gcd(int x, int y) {
        if (x == y) // base case: when both numbers become equal, that value is the GCD
            return x;
        else if (x > y) // if x is larger, subtract y from x
            return gcd(x - y, y);
        else // if y is larger, subtract x from y
            return gcd(x, y - x);
    }
}
        /*what is the output of this code?
        The output of the code is 6.
        - modify it to find the gcd using subtraction instead of %.
        The output is still the Same.

        */

