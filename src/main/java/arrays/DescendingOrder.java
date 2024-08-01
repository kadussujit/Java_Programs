package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class DescendingOrder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int[] array = new int[size];

        System.out.println("Enter elements of array: ");

        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
        sc.close();

        arraysInDescendingOrder(array);
        System.out.println("Array in descending order:");
        System.out.println(Arrays.toString(array));
    }

    public static void arraysInDescendingOrder(int[] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = i+1; j < array.length; j++) {
                if (array[i] < array[j]){
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }

    }
}
