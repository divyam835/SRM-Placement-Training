import java.util.Scanner;

public class armstrongNos {
    public static void main(String[] lunds){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number u want to check :- ");
        int n = sc.nextInt();
        int x = n;
        int length = String.valueOf(n).length();
        int sum = 0;

        while(n != 0){
            int digit = n % 10;
            int multi = 1;
            for(int i = 0; i<length; i++){
                multi = multi * digit;
            }
            sum = sum + multi;
            n = n/10;
            System.out.println("digit :- " + digit);
            System.out.println("multi :- " + multi);
            System.out.println("n :- " + n);
            System.out.println("sum :- " + sum);
            System.out.println("---------------------------------------------");
        }

        if(x == sum){
            System.out.println("Yes the number is Armstrong");
        }
        else{
            System.out.println("Nope");
        }
    }
}
