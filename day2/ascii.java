import java.util.Scanner;

public class operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Character :");
        char c = sc.next().charAt(0);
        
        if(c>=48 && c<=57) {
        	System.out.println("Number");
        }else if(c==32) {
        	System.out.println("Space");
        }else if((c>=65 && c<=90) || (c>=97 && c<=122)) {
        	System.out.println("Alphabet");
        }else {
        	System.out.println("Special Character");
        }
    }
}