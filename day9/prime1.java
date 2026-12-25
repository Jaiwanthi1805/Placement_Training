import java.util.*;

class prime1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number :");
        int n = sc.nextInt();
        int count = 0;

        if (n == 1) {
            System.out.println("no");
        }
        else {

            for (int i = 1; i <= n; i++) {

                if (n % i == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println("yes");
            }
            else {
                System.out.println("no");
            }
        }
    }
}