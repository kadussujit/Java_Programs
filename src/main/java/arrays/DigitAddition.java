package arrays;

public class DigitAddition {

    public static void main(String[] args) {
        //Write down a Java program to find elements from an array whose sum is 7

        int [] arr = new int[]{12,16,25,56,61,66};
        digitAddition(arr);
    }

    public static void digitAddition(int[] arr){
        for (int i : arr) {
            int num = i;
            int sum = 0;
            while (num > 0) {
                int remainder = num % 10;
                sum = sum + remainder;
                num = num / 10;
            }
            if (sum == 7) {
                System.out.println("Element with sum 7 found: " + i);
            }
        }

    }

}
