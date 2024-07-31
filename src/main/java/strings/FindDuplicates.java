package strings;

import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class FindDuplicates {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        findDuplicates(input);
        findDuplicatesUsingHashMap(input);

    }

    public static void findDuplicates(String input){
        /*
        Using normal looping
         */

        char[] chars = input.toCharArray();

        for (int i=0; i<chars.length; i++){
            int count = 1;
            for (int j= i+1; j<chars.length; j++){
                if (chars[i] == chars[j] && chars[i] != ' '){
                    count++;
                    chars[j] = '0';
                }
            }
            if (count>1 && chars[i] != '0'){
                System.out.println(chars[i]+" is repeated "+count+" times");
            }
        }
    }

    public static void findDuplicatesUsingHashMap(String input){
        /*
        Find duplicate characters in a string using HashMap
         */
        System.out.println("Duplicate characters using Hashmap");

        if (input.isBlank() || input.isEmpty()){
            throw new NullPointerException("Input string cannot be empty");
        }

        Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();

        for (Character ch: input.toCharArray()){
            if (ch != ' ') {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }

        for (Map.Entry<Character,Integer> entry: map.entrySet()){
            if (entry.getValue()>1){
                System.out.println(entry.getKey()+" is repeated "+entry.getValue()+" times");
            }
        }
    }

}
