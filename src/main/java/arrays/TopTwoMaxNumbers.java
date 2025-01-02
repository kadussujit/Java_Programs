package arrays;

import java.util.*;

public class TopTwoMaxNumbers {
    /*
    Write a program to find top two maximum numbers in an array
    Input = [5,34,78,2,45,1,99,23]
    First Max: 99
    Second Max: 78
     */

    public static void main(String[] args) {
        int[] arr = {5, 34, 78, 2, 45, 1, 99, 23};
        System.out.println("Input Array: " + Arrays.toString(arr));

        findTopTwoMaxNumbers(arr);
    }

    private static void findTopTwoMaxNumbers(int[] arr){
        // Initialize variables to hold the top two maximum values
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num: arr){
            if (num > firstMax){
                //Update both firstMax and secondMax
                secondMax = firstMax;
                firstMax = num;
            } else if (num > secondMax && num != firstMax) {
                // Update only secondMax if the current number is smaller than firstMax but larger than secondMax
                secondMax = num;
            }
        }
        System.out.println("First Max: "+firstMax);
        System.out.println("Second Max: "+secondMax);
    }
}
