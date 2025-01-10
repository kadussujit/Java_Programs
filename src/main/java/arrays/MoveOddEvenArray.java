package arrays;

import java.util.Arrays;

public class MoveOddEvenArray {
    /*
    Move all odd numbers to the front and even numbers to the end fo the array.
    arr[] = {1,2,3,4,5,6,7,8}
    output: [1,3,5,7,2,4,6,8]
     */
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};

        System.out.println("Original Array: "+ Arrays.toString(arr));

        System.out.println("Rearranged Array: "+ Arrays.toString(rearrangeArray(arr)));

    }

    private static int[] rearrangeArray(int[] arr){
        int index = 0;

        int[] result = new int[arr.length];

        // First, place all odd numbers at the front
        for(int num : arr){
            if(num % 2 != 0){
                result[index] = num;
                index++;
            }
        }

        // Then, place all even numbers at the end
        for (int num : arr){
            if(num % 2 == 0){
                result[index] = num;
                index++;
            }
        }
        return result;
    }
}
