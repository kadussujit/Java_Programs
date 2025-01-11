package practice;

import java.util.Scanner;

public class Fibonacci_series {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of integers for Fibonacci Series: ");
        int n = scanner.nextInt();

        Fibonacci(n);
    }

    public static void Fibonacci(int n){
        if (n < 0){
            System.out.println("Please enter a positive integer.");
        }

        int num1 = 0;
        int num2 = 1;

        if (n >= 1){
            System.out.print(num2);
        }

        for (int i = 2; i <= n; i++) {
            int num3 = num1 + num2;
            System.out.print(", "+num3);
            num1 = num2;
            num2 = num3;
        }
    }
}
