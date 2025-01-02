package arrays;

import java.util.Arrays;

public class MoveZeroesToEnd {
    /*
    Write a java program to move all zeroes to end of the array
    Input = [1,2,0,4,3,0,5,0]
    Output = [1,2,4,3,5,0,0,0]
     */

    public static void main(String[] args) {
        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};
        System.out.println("Input Array: " + Arrays.toString(arr));

        moveZeroesToEnd(arr);
        System.out.println("Output: " + Arrays.toString(arr));
    }

    private static void moveZeroesToEnd(int[] arr){
        // nonZeroPos keeps track of where we should place the next non-zero element
        int nonZeroPos = 0;

        // First pass: Move all non-zero elements to the front
        // maintaining their relative order
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                // If we find a non-zero element, move it to the nonZeroPos
                // and increment nonZeroPos
                arr[nonZeroPos] = arr[i];
                nonZeroPos++;
            }
        }

        // Second pass: Fill the remaining positions with zeros
        // Starting from where we left off (nonZeroPos)
        while (nonZeroPos < arr.length) {
            arr[nonZeroPos] = 0;
            nonZeroPos++;
        }
    }
}
