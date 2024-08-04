package strings;

import java.util.Scanner;

public class Substrings {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        System.out.println(getMiddle(s));
    }

    public static String getMiddle(String str) {
        /*
        Write a method in Java that returns the middle character(s) of a given string.
        If the string length is even, return the middle two characters.
         */
        int length = str.length();
        int middle = length / 2;
        System.out.println(middle);
        if (length % 2 == 0) {
            return str.substring(middle - 1, middle + 1);
        } else {
            return str.substring(middle, middle + 1);
        }
    }


}
