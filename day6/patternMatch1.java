import java.util.regex.*;

public class Main {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("[a-zA-Z]+");
        Pattern p1 = Pattern.compile("[0-9]+");
        Pattern p2 = Pattern.compile("[0-9a-zA-Z]+");
        
        Matcher m = p.matcher("Hello123java445");
       
        while(m.find()) {
        	System.out.println(m.group());
        }
    }
}