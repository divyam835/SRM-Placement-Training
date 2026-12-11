import java.util.Scanner;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        for(int i = 2; i<=n/2; i++){
            if(n%i == 0){
                a = 1;
                break;
            }
        }

        if(a==1){
                System.out.println("composite");
        }
        else{
                System.out.println("prime");
            
        }   
    }
}
