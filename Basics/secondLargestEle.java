import java.util.Scanner;
public class secondLargestEle {
    public static void main(String[] lunds){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in an Array :- ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i<n; i++){
            System.out.print("Enter element number " + (i+1) + " :- ");
            arr[i] = sc.nextInt();
            System.out.println();
        }

        int max = 0;
        int secL = 0;
        for(int i = 0; i<n; i++){
            if(max < arr[i]){
                secL = max; 
                max = arr[i];
            }
            else if(secL < arr[i] && arr[i] < max){
                secL = arr[i];
            }
        }
        System.out.println("Second largest number in the array is :- " + secL);
    }
}
