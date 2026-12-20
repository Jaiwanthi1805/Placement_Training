import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n : ");
        int n = sc.nextInt();
        
        int arr[] = new int[n];
        System.out.println("Enter " + n + " Elements :");
        
        for(int i=0;i<n;i++) {
        	arr[i]=sc.nextInt();
        }
        
        int j=0;
        for(int i=1;i<n;i++) {
        	if(arr[i]!=arr[j]) {
        		j++;
        		arr[j]=arr[i];
        	}
        }
        int c=j+1;
        System.out.println("Array :");
        for(int i=0;i<c;i++) {
        	System.out.print(arr[i]+" ");
        }
    }
}