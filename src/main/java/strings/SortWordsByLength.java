package strings;

import java.util.Arrays;
import java.util.Comparator;

public class SortWordsByLength {

    /*
    Given a string containing multiple words separated by spaces, write a Java program to sort the words based on their length.
    For example,
    input = cat catches a caterpillar
    output = a cat catches caterpillar

     */

    public static void main(String[] args) {
        String input = " cat catches a caterpillar";
//        String input = "he is from the city called HYD";
        System.out.println("Original string: " + input);

        String output_1 = reorder_string_by_length_using_comparator(input);
        System.out.println("Ouput using Comparator: " + output_1);

        String output_2 = reorder_string_by_length_using_loop(input);
        System.out.println("Output using loop: " + output_2);
    }

    private static String reorder_string_by_length_using_comparator(String input){
        String [] words = input.trim().split("\\s+");

        // Sorting order - Ascending (default)
        Arrays.sort(words, Comparator.comparingInt(String::length));

        // For sorting order - Descending
        // Arrays.sort(words, Comparator.comparingInt(String::length).reversed());

//        String output = String.join(" ", words);
//        return output;
        return String.join(" ", words);
    }

    /*
    This method sort by length, and if lengths are equal, sort alphabetically (ignoring case).
     */
    private static String reorder_string_by_length_using_loop(String input){
        String [] words = input.trim().split("\\s+");

        for (int i=0; i< words.length; i++){
            for (int j = i+1; j< words.length; j++){
                if (words[i].length() > words[j].length()){
                    String temp = words[i];
                    words[i] = words[j];
                    words[j] = temp;
                }
                else if (words[i].length() == words[j].length()) {
                    if (words[i].compareToIgnoreCase(words[j]) > 0){
                        String temp = words[i];
                        words[i] = words[j];
                        words[j] = temp;
                    }
                }
            }
        }

//        String output = String.join(" ", words);
//        return output;
        return String.join(" ", words);
    }

}
