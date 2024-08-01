package strings;

import java.util.Scanner;

public class ChangeCase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        System.out.println(changeCaseOfString(input));
        System.out.println(toggleCase(input));
    }

    //approach 1
    public static String changeCaseOfString(String input){
        /*
        Write a program to convert lower case to upper case and vice versa
         */
        StringBuilder sb = new StringBuilder(input);

        char[] arr = input.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            if (Character.isLowerCase(arr[i])){
                sb.setCharAt(i, Character.toUpperCase(arr[i]));
            } else if (Character.isUpperCase(arr[i])) {
                sb.setCharAt(i, Character.toLowerCase(arr[i]));
            }
        }

        return sb.toString();
    }

    //approach 2
    public static String toggleCase(String input){
        StringBuilder sb = new StringBuilder();

        for (char ch: input.toCharArray()){
            if (Character.isLowerCase(ch)){
                sb.append(Character.toUpperCase(ch));
            } else if (Character.isUpperCase(ch)) {
                sb.append(Character.toLowerCase(ch));
            }
        }

        return sb.toString();
    }

}
