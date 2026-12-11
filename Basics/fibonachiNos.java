import java.util.Scanner;

public class fibonachiNos {
    public static void main(String[] lunds){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;
        int sum = 0;

        System.out.print(a + " " + b + " ");
        while(n != 0){
            sum = a + b;
            a = b;
            b = sum;
            System.out.print(sum + " ");
            n--;
        }
    }
}