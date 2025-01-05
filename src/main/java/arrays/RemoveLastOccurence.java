package arrays;

import java.util.Arrays;

public class RemoveLastOccurence {
    /*
    Delete the last occurrence of an element in an array input.
    arr = [1,2,3,4,1,2,3,4,5,6,2,4,2,5]
    number = 2
    output = [1,2,3,4,1,2,3,4,5,6,2,4,5]
     */
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,1,2,3,4,5,6,2,4,2,5};
        int number = 2;

        System.out.println("Original: "+ Arrays.toString(arr));

        int[] result = removeLastOccurrence(arr, number);
        System.out.println("Output: " + Arrays.toString(result));

    }

    private static int[] removeLastOccurrence(int[] arr, int number) {
        int index = -1;

        // Find the index of the last occurrence of the number
        for(int i=0; i<arr.length; i++){
            if (arr[i] == number){
                index = i;
            }
        }

        // If the number is not found, return the original array
        if (index == -1){
            return arr;
        }

        // Create a new array with one less element
        int [] newArr = new int[arr.length-1];
        int j = 0;

        // Copy elements to the new array, skipping the last occurrence of the number
        for (int i=0; i< arr.length; i++){
            if(i != index){
                newArr[j++] = arr[i];
            }
        }
        return newArr;
    }
}
