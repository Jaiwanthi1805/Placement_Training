import java.util.Scanner;
import java.util.regex.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        String str = sc.nextLine();

        Pattern p = Pattern.compile("^[6-9][0-9]{9}$");
        Matcher m = p.matcher(str);

        if(m.matches()){
            System.out.println("Valid mobile number");
        }else{
            System.out.println("Invalid");
        }
    }
}