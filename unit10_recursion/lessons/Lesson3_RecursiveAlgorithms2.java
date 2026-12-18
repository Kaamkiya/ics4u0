public class Lesson3_RecursiveAlgorithms2 {
    public static void main(String[] args) {
        System.out.println(fib(10));
        System.out.println(factorial(6));
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(recursiveSearch(a, 6, 0));
    }

    // find nth element of fibonacci sequence
    public static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fib(n-1) + fib(n-2);
    }

    // find factorial of a given integer
    public static int factorial(int n) {
        if (n < 2) return 1;
        return n*factorial(n-1);
    }

    // recursive search
    public static int recursiveSearch(int[] a, int target, int index) {
        if (index >= a.length) return -1;
        if (a[index] == target) return index;
        return recursiveSearch(a, target, index+1);
    }
}
