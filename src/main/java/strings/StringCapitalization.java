package strings;

public class StringCapitalization {
    /*
    Write a Java program that takes a string as input and capitalizes the first letter of each word in the string.
    The input string may contain multiple words separated by spaces.
    The program should handle spaces correctly and return the transformed string.
    str = "i love coding"
    output = "I Love Coding"
     */

    public static void main(String[] args) {
        String str = "i love coding";
        System.out.println("Input: "+str);
        System.out.println("Output: "+capitalize(str));
    }

    private static String capitalize(String str) {
        //Handle the case where the input string is empty
        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
        }
        return result.toString().trim();
    }
}
