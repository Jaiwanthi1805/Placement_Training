import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        System.out.println("Enter array elements:");
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter target element:");
        int target = sc.nextInt();

        for(int i=0;i<arr.length;i++) {
        	if(arr[i]==target) {
        		System.out.println("Index : "+i);
        		System.out.println("Position : "+(i+1));
        		return;
        		
        	}	
        }
        System.out.println("Not found");
    }
}