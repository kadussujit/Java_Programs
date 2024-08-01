package arrays;

import java.util.Scanner;

public class HighestNum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter elements of array: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        System.out.println(highestNum(arr));
    }

    public static int highestNum(int[] arr){
        int highest = arr[0];

        for (int j : arr) {
            if (j > highest) {
                highest = j;
            }
        }
        System.out.print("Highest number in the array is: ");
        return highest;
    }
}
