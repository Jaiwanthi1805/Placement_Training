import java.util.Scanner;
import java.util.Arrays;

public class squareOfArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++){
            arr[i] = arr[i]*arr[i];
        }

        Arrays.sort(arr);
        
        System.out.println("Squares of an Array after sorting :");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}