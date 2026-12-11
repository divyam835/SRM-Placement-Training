import java.util.Scanner;
public class PrimeBetween {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number :- ");
        int n = sc.nextInt();

        for (int j = 2; j <= n; j++) {
            boolean prime = true;
            for (int i = 2; i <= j/2; i++) {
                if (j % i == 0) {
                    prime = false;
                    break; 
                }
            }

            if (prime) {
                System.out.print(j + " ");
            }  
        }
    }
}