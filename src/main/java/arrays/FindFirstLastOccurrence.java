package arrays;

import java.util.*;

public class FindFirstLastOccurrence {
    /*
    Find the First and Last Occurrence of a Number in an Array
    Input: arr = [2, 10, 5, 2, 7, 2, 5, 7, 8, 9, 2]
    number = 2
    Output:[1, 11]
     */

    // Method to find both first and last occurrence in a single pass
    public static int[] findOccurrences(int[] arr, int number) {
        // Initialize result array with -1 to handle cases where number isn't found
        int[] result = {-1, -1};

        // Handle edge case of empty array
        if (arr == null || arr.length == 0) {
            return result;
        }

        // We'll keep track of both first and last occurrence as we traverse
        boolean firstFound = false;

        // Single pass through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                // If this is the first time we've found the number
                if (!firstFound) {
                    result[0] = i + 1;  // Store first occurrence (1-based indexing)
                    firstFound = true;
                }
                // Update last occurrence every time we find the number
                result[1] = i + 1;  // Store last occurrence (1-based indexing)
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // Test array and target number
        int[] arr = {2, 10, 5, 2, 7, 2, 5, 7, 8, 9, 2};
        int number = 2;

        // Print input for clarity
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Number to find: " + number);

        // Find and print occurrences
        int[] result = findOccurrences(arr, number);
        System.out.print("Output: "+ Arrays.toString(result));
    }
}
