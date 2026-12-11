import java.util.Scanner;

public class reverseNumber {
    public static void main(String[] lunds){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you want to reverse :- ");
        int n = sc.nextInt();
        int original = n;

        int reverse = 0;
        while(n != 0){
            int digit = n%10;
            n = n / 10;
            reverse = (reverse*10) + digit;
            System.out.println("digit :- " + digit);
            System.out.println("n :- " + n);
            System.out.println("sum :- " + reverse);
            System.out.println("---------------------------------------------");
        }
        if(original == reverse){
            System.out.println("it is a palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}