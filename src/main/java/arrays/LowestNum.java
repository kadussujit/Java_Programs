package arrays;

import java.util.Scanner;

public class LowestNum {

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

        System.out.println(lowestNum(arr));
    }

    public static int lowestNum(int[] arr){
        int lowest = arr[0];

        for (int i: arr){
            if (i < lowest){
                lowest = i;
            }
        }
        System.out.print("Lowest element in the array is: ");
        return lowest;
    }
}
