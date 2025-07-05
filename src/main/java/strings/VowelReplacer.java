package strings;

public class VowelReplacer {
    /*Write a Java program that takes a single word as input and replaces each vowel in the word with an increasing integer starting from 1.
    The order of vowels replaced should match their appearance in the word (left to right). The consonants remain unchanged.
    e.g.
    input = "tomorrow"
    output = t1m2rr3w
    */
    public static void main(String[] args) {
        String input = "tomorrow";
        String output = transformVowels(input);
        System.out.println("Input: " + input);
        System.out.println("Output: " + output);
    }

    private static String transformVowels(String input){
        StringBuilder result = new StringBuilder();

        String vowels = "aeiouAEIOU";
        int vowelCount = 1;

        for (char ch: input.toCharArray()){
            if (vowels.indexOf(ch) != -1){
                result.append(vowelCount++);
            }
            else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
