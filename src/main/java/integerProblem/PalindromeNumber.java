package integerProblem;

public class PalindromeNumber {

    public boolean isPalindrome(int x){
        int num = x;
        int reverse=0;

        while(num>0){
            int remainder = num%10;
            reverse = reverse*10 + remainder;
            num = num / 10;
        }

        if(reverse == x){
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {
        PalindromeNumber p = new PalindromeNumber();

        System.out.println(p.isPalindrome(-44));
    }
}
