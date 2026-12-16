import java.util.Scanner;
public class demo {
    public static void main(String[] args){

	    Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int first = 0;
        int second = 1;
        int count = 1;

        while (count <= n) {

            System.out.print(first + " ");

            int next = first + second;

            first = second;
            second = next;

            count++;
        }
    }
}