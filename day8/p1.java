import java.util.Scanner;

public class RemoveElement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to remove: ");
        int val = sc.nextInt();

        int k = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != val) {
                arr[k] = arr[i];
                k++;
            }
        }

        System.out.println("Array after removing element:");

        for(int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}