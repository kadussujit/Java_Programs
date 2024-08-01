package strings;

import java.util.Scanner;

public class AlternateToggleCase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println(toggleCase(input));
    }

    /*Write a java program to convert alternate characters to uppercase
     * e.g.
     * Input : maharashtra
     * Output: mAhArAsHtRa
     *
     * Write a Java program to convert lower case string to upper case at odd position only.
     */
    public static String toggleCase(String input){
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (i%2 == 0){
                sb.append(Character.toUpperCase(ch));
            }
            else {
                sb.append(Character.toLowerCase(ch));
            }
        }
        return sb.toString();
    }
}
