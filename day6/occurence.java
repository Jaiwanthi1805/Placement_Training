import java.util.Scanner;
public class FirstOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the main string: ");
        String str = sc.nextLine();

        System.out.print("Enter the Character to search: ");
        String ch = sc.nextLine();

        int index = str.indexOf(ch);

        System.out.println("Index of first occurrence: " + index);

        sc.close();
    }
}
