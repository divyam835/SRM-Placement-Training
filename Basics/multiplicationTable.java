import java.util.Scanner;

public class multiplicationTable{
    public static void main(String[] chuts){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the number :- ");
            int n = sc.nextInt();

            for(int i = 1; i<=10; i++){
                System.out.println(n + " X " + i + " = " + (n*i));
            }
    }
}