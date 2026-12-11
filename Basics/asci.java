import java.util.Scanner;
public class asci {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        System.out.println("ASCCI value is :- " + (int)ch);
    }
}