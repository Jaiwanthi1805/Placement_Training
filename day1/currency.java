import java.util.Scanner;

class Currency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amount: ");
        int amount = sc.nextInt();

        int n1 = amount / 500;
        amount = amount % 500;

        int n2 = amount / 200;
        amount = amount % 200;

        int n3 = amount / 100;
        amount = amount % 100;

        int n4 = amount / 50;
        amount = amount % 50;

        int n5 = amount / 20;
        amount = amount % 20;

        int n6 = amount / 10;
        amount = amount % 10;

        System.out.println("500 Notes = " + n1);
        System.out.println("200 Notes = " + n2);
        System.out.println("100 Notes = " + n3);
        System.out.println("50 Notes = " + n4);
        System.out.println("20 Notes = " + n5);
        System.out.println("10 Notes = " + n6);
        System.out.println("Remaining Amount = " + amount);
    }
}
