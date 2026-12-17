public class Lesson2_RecursiveAlgorithms {
    public static void main(String[] args) {
        System.out.println(reverse("abcde"));
        System.out.println(palindrome("abcba"));
        System.out.println(palindrome("abcde"));
        System.out.println(countChars("abcba", 'a'));
    }

    // write a method that accepts a string and reverses it
    public static String reverse(String s) {
        if (s.length() > 0) {
            // recursive case
            return reverse(s.substring(1)) + s.charAt(0);
        }
        return ""; // base case
    }

    // write a method that accepts a string and returns whether it's a palindrome
    public static boolean palindrome(String s) {
        if (s.length() < 2) {
            return true;
        }
        if (s.charAt(0) == s.charAt(s.length()-1)) {
            return palindrome(s.substring(1, s.length()-1));
        }
        return false;
    }

    // write a method that accepts a string and a char value, then returns the
    // number of chars in the string
    public static int countChars(String s, char c) {
        if (s.length() == 0) {
            return 0;
        }
        if (s.charAt(0) == c) {
            return 1 + countChars(s.substring(1), c);
        }
        return countChars(s.substring(1), c);
    }
}
