public class Task1 {
    public static void main(String[] args) {
        countDown(10); // example call
    }

    public static void countDown(int num) {
        if (num <= 0) { // base case
            System.out.println("Blastoff!");
        } else {
            if (num % 2 == 0) { // print only even numbers
                System.out.println(num);
            }
            countDown(num - 1); // recursive call
        }
    }
}
    //What is the output of this code?
     /*The output of the code is 5...
    4...
    3...
    2...
    1...
    Blastoff!*/
    /* - modify it so that it prints only the even numbers.
         What is the time complexity of this algorithm and why?
        The time complexity of the countDown algorithm is O(n) becuase it makes
        one recursive call for every decrement of num - 1.*/

