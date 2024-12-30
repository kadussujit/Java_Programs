package strings;

import java.util.*;
import java.util.Scanner;

public class RemoveDuplicateWords {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        sc.close();

        System.out.println(removeDuplicate(input));
    }

    public static String removeDuplicate(String input){
        /*
        e.g. Input = I am very very happy
        Output = I am very happy
        */
        String[] arr = input.split("\\s+");

        Set<String> set = new LinkedHashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        StringBuilder sb = new StringBuilder();

        for(String s: set){
            if (sb.length()>0){
                sb.append(" ");
            }
            sb.append(s);
        }

        return sb.toString();
    }


}