import java.util.Scanner;

public class StringRotation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter s1: ");
        String s1 = sc.nextLine();

        System.out.print("Enter s2: ");
        String s2 = sc.nextLine();

        if (s1.length() == s2.length() && (s2+s2).contains(s1)) {
            System.out.println("Rotation");
        }
        else {
            System.out.println("Not a Rotation");
        }
    }
}
