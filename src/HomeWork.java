//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public class HomeWork {

    // Recursively prints "Hello World" n times
    public static void printHelloWorld(int n) {
        if (n <= 0) // base case: stop when n reaches 0
            return;
        System.out.println("Hello World");
        printHelloWorld(n - 1); // recursive call with decremented n
    }

    // Recursively calculates the sum of all numbers between n1 and n2 that are multiples of 7
    public static int sumMultiplesOf7(int n1, int n2) {
        if (n1 > n2) // base case: when the start exceeds the end
            return 0;
        int add = (n1 % 7 == 0) ? n1 : 0; // include n1 only if it’s a multiple of 7
        return add + sumMultiplesOf7(n1 + 1, n2); // recursive call for the next number
    }

    // Recursive implementation of binary search
    public static int binarySearch(int[] arr, int low, int high, int key) {
        if (low > high) // base case: element not found
            return -1;

        int mid = low + (high - low) / 2; // calculate middle index

        if (arr[mid] == key) // element found
            return mid;
        else if (arr[mid] > key) // search in the left half
            return binarySearch(arr, low, mid - 1, key);
        else // search in the right half
            return binarySearch(arr, mid + 1, high, key);
    }

    public static void main(String[] args) {
        // Task 1: Print "Hello World" 3 times
        printHelloWorld(3);

        // Task 2: Calculate and print the sum of all multiples of 7 between 1 and 30
        System.out.println("Sum of multiples of 7: " + sumMultiplesOf7(1, 30));

        // Task 3: Perform a recursive binary search on a sorted array
        int[] arr = {1, 3, 5, 7, 9, 11};
        System.out.println("Index of 7: " + binarySearch(arr, 0, arr.length - 1, 7));
    }
}