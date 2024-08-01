package strings;

import java.util.Scanner;

public class CountChars {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        sc.close();

        System.out.println(countChars(input));
    }

    public static int countChars(String input){
        char[] arr = input.toCharArray();

        int count = 0;
        for (char c : arr) {
            if (Character.isLetter(c)) {
                count++;
            }
        }
        System.out.print("Number of characters in the string are ");
        return count;
    }
}
