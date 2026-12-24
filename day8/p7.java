import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter sorted array elements:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int i = 0;
        int j = numbers.length - 1;

        while (i < j) {

            int sum = numbers[i] + numbers[j];

            if (sum == target) {

                System.out.println("Indices: " + (i + 1) + ", " + (j + 1));
                System.out.println("Numbers: " + numbers[i] + ", " + numbers[j]);
                break;
            }
            else if (sum < target) {
                i++;
            }
            else {
                j--;
            }
        }
        if(i>=j){
            System.out.println("Pair not found");
        }
    }
}