package practice;

import java.util.Scanner;

public class PrimeNumber {
    public static boolean isPrime(int num){
        if (num <= 1) {
            return false;
        }

        for (int i = 2; i<= Math.sqrt(num); i++){
            if (num % i == 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        scanner.close();

        System.out.println(isPrime(num));
    }
}
