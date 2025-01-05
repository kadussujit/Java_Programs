package strings;

public class PalindromeCharacters {
    /*
    Write a Java program to calculate the minimum number of characters that need to be added
    to a given string to make it a palindrome.
     */

    public static void main(String[] args) {
        String s = "abcd";
        int charactersToAdd = minCharactersToAdd(s);
        System.out.println("Input: " + s);
        System.out.println("Number of characters to add: " + charactersToAdd);
    }

    /**
     * Calculates the minimum number of characters to be added to make the given string a palindrome.
     *
     * @param s The input string
     * @return The minimum number of characters to be added
     */
    public static int minCharactersToAdd(String s) {
        int n = s.length();
        int suffixLength = 0;

        // Check suffix palindrome by comparing original and reversed string
        for (int i = 0; i < n; i++) {
            if (isPalindrome(s.substring(i))) {
                suffixLength = n - i;
                break;
            }
        }

        // The number of characters to add = Total length - Palindromic suffix length
        return n - suffixLength;
    }

    /**
     * Checks if the given string is a palindrome.
     *
     * @param str The string to check
     * @return true if the string is a palindrome, false otherwise
     */
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
