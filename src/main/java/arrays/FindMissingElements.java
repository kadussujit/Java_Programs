package arrays;

import java.util.*;

public class FindMissingElements {
    /*
    Find the Missing Elements in a Sorted Array
    Input: arr = [1, 2, 3, 4, 7, 8, 10]
    Output:[5, 6, 9]
     */
    public static void main(String[] args) {
        // Test the function with the given example
        int[] arr = {1, 2, 3, 4, 7, 8, 10};

        List<Integer> missing = findMissingElements(arr);

        // Print the results
        System.out.println("Input Array: " + Arrays.toString(arr));
        System.out.println("Missing Elements: " + missing);

    }

    public static List<Integer> findMissingElements(int[] arr) {
        // Create a list to store missing elements
        List<Integer> missingElements = new ArrayList<>();

        // Handle edge cases
        if (arr == null || arr.length < 2) {
            return missingElements;
        }

        // Iterate through the array and find missing numbers
        // We look at adjacent elements to find gaps
        for (int i = 0; i < arr.length - 1; i++) {
            // Calculate the difference between adjacent elements
            int diff = arr[i + 1] - arr[i];

            // If difference is greater than 1, there are missing elements
            if (diff > 1) {
                // Add all numbers in the gap to our result list
                for (int j = 1; j < diff; j++) {
                    missingElements.add(arr[i] + j);
                }
            }
        }

        return missingElements;
    }
}
