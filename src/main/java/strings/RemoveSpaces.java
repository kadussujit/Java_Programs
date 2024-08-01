package strings;

import java.util.Scanner;

public class RemoveSpaces {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        sc.close();

        System.out.println(removeSpaces(input));
    }

    public static String removeSpaces(String input){
        input = input.replaceAll("\\s+", "");
        return input;
    }
}
