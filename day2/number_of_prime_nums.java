import java.util.Scanner;
public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N value: ");
        int n = sc.nextInt();

        int count = 0;
        int num = 2;

        while (count < n) {
            int j = 2;

            while (j < num && num % j != 0) {
                j++;
            }
            if (j == num) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
    }
}