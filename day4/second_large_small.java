import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int secondLarge = arr[0];
        int secondSmall = arr[0];

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLarge = largest;
                largest = arr[i];
            }
            else if (arr[i] != largest && arr[i] > secondLarge) {
                secondLarge = arr[i];
            }

            if (arr[i] < smallest) {
                secondSmall = smallest;
                smallest = arr[i];
            }
            else if (arr[i] != smallest && arr[i] < secondSmall) {
                secondSmall = arr[i];
            }
        }
        System.out.println("Second Largest element is: " + secondLarge);
        System.out.println("Second Smallest element is: " + secondSmall);
    }
}