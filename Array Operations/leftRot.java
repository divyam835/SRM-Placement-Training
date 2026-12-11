import java.util.Scanner;
public class leftRot {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements present in an array :- ");
        int n = sc.nextInt();
        System.out.println("Enter the number of elements you want to rotate :- ");
        int r = sc.nextInt();

        int[] arr = new int[(n+2)];
        System.out.println("Now eneter the elements of the array one by one : ");
        for(int i = 0; i<n; i++){
            System.out.print("Enter the element number " + (i+1) + " :- ");
            arr[i] = sc.nextInt();
        }
        
        System.out.println("Rotated array :- ");

        for(int i = 0; i<r; i++){
            arr[n] = arr[i];
            for(int j = 0; j<n; j++){
                arr[j] = arr[j+1];
            }
        }
        System.out.print("Rotated array :- ");
        for(int i = 0; i<n; i++){
        System.out.print(arr[i] + " ");
        }
    }
}