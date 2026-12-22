import java.util.Scanner;
import java.util.regex.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        Pattern p = Pattern.compile("[0-9]");
        Matcher m = p.matcher(str);

        int count = 0;

        while(m.find()){
            count++;
        }
        System.out.println("Digits : "+ count);
    }
}