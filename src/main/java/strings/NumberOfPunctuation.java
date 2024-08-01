package strings;

import java.util.Scanner;

public class NumberOfPunctuation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        sc.close();

        System.out.println(countPunctuation(input));
    }

    public static int countPunctuation(String input){
        /*
        Write a program to count total number of punctuation characters exists in a string
         */

        int count = 0;
        for (char ch: input.toCharArray()){
            if (ch != ' ' && !Character.isLetterOrDigit(ch)){
                count++;
            }
        }

        return count;
    }
}
