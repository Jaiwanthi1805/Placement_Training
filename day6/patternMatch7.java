import java.util.Scanner;
import java.util.regex.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Email: ");
        String str = sc.nextLine();

        Pattern p = Pattern.compile("^[a-zA-Z0-9.%_+]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
        Matcher m = p.matcher(str);

        if(m.matches()){
            System.out.println("Valid Email");
        }else{
            System.out.println("Invalid");
        }
    }
}