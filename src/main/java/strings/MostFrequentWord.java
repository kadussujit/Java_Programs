package strings;

import java.util.*;
import java.util.Map.Entry;

public class  MostFrequentWord {
    /*
    Write a java program to find the word with the highest frequency in a string.
    String str = This is a test. This test is just a test.
    Most repeated word: test
    No of occurence: 3

    str = "apple banana apple orange banana apple"
    Most repeated words: [apple]
    Repeated 3 times

    str = "Dog dog DOG doG cat CAT"
    Most repeated words: [dog]
    Repeated 4 times

    str = "Hi! How are you? I hope you are doing well. Are you okay?"
    Most repeated words: [are, you]
    Repeated 3 times

    str = "test123! test test."
    Most repeated words: [test]
    Repeated 2 times

     */

    public static void main(String[] args) {
        String str = "This is a test. This test is just a test. I am testing the test.";

        findMostFrequentWord(str);
    }

    private static void findMostFrequentWord(String str) {
        // Split the string into words and normalize by converting to lowercase
        String[] words = str.toLowerCase().replaceAll("[^a-z\\s]", "").split("\\s+");

        // Use a HashMap to count word occurrences
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }

        // Find the words with the highest frequency
        int maxFreq = 0;
        List<String> mostFrequentWords = new ArrayList<>();
        for (Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFreq) {
                // Update max frequency and clear the list
                maxFreq = entry.getValue();
                mostFrequentWords.clear();
                mostFrequentWords.add(entry.getKey());
            }
            else if (entry.getValue() == maxFreq) {
                // Add to the list of most frequent words
                mostFrequentWords.add(entry.getKey());
            }
        }
        System.out.println("Most repeated words: " + mostFrequentWords);
        System.out.println("Number of occurrences: " + maxFreq);
    }
}
