public class Lesson1_RecursionConcept {
    public static void main(String[] args) {
        System.out.println(f(4));
        System.out.println(g(100));
        System.out.println(gcd(48, 36));
    }

    // write a recursive function
    // f(n) = 3(n-1)-1, where 0<n
    public static int f(int n) {
        if (n == 1) return 2; // base case
        return 3*f(n-1)-1; // recursive case
    }

    // g(x) = x + g(x-1), where 1<=n
    public static int g(int x) {
        if (x == 1) return 1; // base case
        return g(x-1)+x; // recursive case
    }

    public static int gcd(int a, int b) {
        if (b == 0) return a; // base case
        return gcd(b, a%b); // recursive case
    }
}
