package strings;

import java.util.Scanner;

public class NumberOfVowels {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        sc.close();

        countVowels(input);
    }

    public static void countVowels(String input){
        /*
        Write a Java Program to count number of vowels in a string
         */
        input = input.toLowerCase();
        int vCount = 0;
        int cCount = 0;

        for(char ch: input.toCharArray()){
            if(ch == 'a' || ch == 'e'|| ch == 'i' || ch == 'o' || ch == 'u'){
                vCount++;
            }
            if (Character.isLetter(ch)) {
                cCount++;
            }
        }

        System.out.println("Vowel count: "+vCount);
        System.out.println("Characters count: "+ cCount);
    }
}
