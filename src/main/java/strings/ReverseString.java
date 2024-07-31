package strings;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string to reverse: ");
        String input = sc.nextLine();

        System.out.println(reverseString(input));
        System.out.println(reverseStringAlongWithWords(input));
        System.out.println(reverseWordsInString(input));

    }

    public static String reverseString(String input){
    /*reverse string in a simple way
    e.g. input = john doe, output = eod nhoj
     */
        StringBuilder result = new StringBuilder();
        for (int i=input.length()-1; i>=0;i--){
            result.append(input.charAt(i));
        }

        return result.toString();
    }

    public static String reverseStringAlongWithWords(String input){
        /*
        Reverse the words
        e.g. input = john doe output = doe john
         */

        String[] str = input.split(" ");

        StringBuilder result = new StringBuilder();

        for (int i=str.length-1; i>=0;i--){
            result.append(str[i]);
            if(i != 0){
                result.append(" ");
            }

        }

        return result.toString();
    }

    public static String reverseWordsInString(String input){
        /*
        Break down the string and reverse its words
        E.g. input = john doe, output= nhoj eod
         */

        String[] str = input.split(" ");

        StringBuilder result = new StringBuilder();

        for (String s : str) {
            char[] ch = s.toCharArray();
            for (int i = ch.length - 1; i >= 0; i--) {
                result.append(ch[i]);
            }
            result.append(" ");
        }
        return result.toString();
    }


}
