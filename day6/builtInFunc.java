import java.util.Scanner;
public class builtInFunc{
    public static void main(String[] args) {
        String s1 = "Java";
        StringBuilder s = new StringBuilder(s1);
        System.out.println(s.append("Program"));
        System.out.println(s.insert(4," "));
        System.out.println(s.replace(5, 11, "PROGRAM"));
        System.out.println(s.reverse());
        System.out.println(s.delete(5, 11));
        System.out.println(s.deleteCharAt(2));
        s.setCharAt(2, 'x');
        System.out.println(s);
        System.out.println(s.charAt(0));
        System.out.println(s.indexOf("v"));
        System.out.println(s.lastIndexOf("a"));
        System.out.println(s.substring(1, 3));
        s1 = s.toString();
        System.out.println(s);
        System.out.println(s1);
    }
}