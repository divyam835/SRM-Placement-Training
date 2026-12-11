import java.io.*;
import java.util.*;
public class strong {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while(n > 0){
            int fact = 1;
            int digit = n % 10;
            n = n / 10; 
            if(digit == 1){
                sum = sum + digit;
            }
            else{
                for(int i = 1; i<=digit; i++){
                    fact = fact * i;
                }
                sum = sum + fact;
            }
        }
    }
}

