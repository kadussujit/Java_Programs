package strings;

import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string:");
        String input = sc.nextLine();
        sc.close();

        System.out.println(isPalindrome(input));
    }

    public static boolean isPalindrome(String input){
        StringBuilder palindrome = new StringBuilder();
        boolean isPalindrome = false;

        for(int i=input.length()-1; i>=0; i--){
            palindrome.append(input.charAt(i));
        }

        if (palindrome.toString().equals(input)){
            isPalindrome = true;
        }else {
            return isPalindrome;
        }

        return isPalindrome;
    }
}
