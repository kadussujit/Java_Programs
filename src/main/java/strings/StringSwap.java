package strings;

import java.util.Scanner;

public class StringSwap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println(swapString(input));

    }

    public static String swapString(String input){
        /*
        Reverse a string such that only characters of string should be reversed and all other should remain in their place
         */
        int left = 0;
        int right = input.length()-1;

        char[] ch = input.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            while (left < right){
                if (!Character.isLetter(ch[left])){
                    left++;
                } else if (!Character.isLetter(ch[right])) {
                    right--;
                }else {
                    char temp = ch[left];
                    ch[left] = ch[right];
                    ch[right] = temp;
                    left++;
                    right--;
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (Character c: ch){
            result.append(c);
        }

        return result.toString();

    }
}
