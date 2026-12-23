import java.time.*;

public class Main {
    public static void main(String[] args) {
    	
    	LocalDate d = LocalDate.now();
        LocalDate d1 = LocalDate.of(2026,12,20);
        LocalDate d2 = LocalDate.of(2026,12,2);
        System.out.println(d2.isBefore(d1));
        System.out.println(d2.isAfter(d1));
        System.out.println(d2.isEqual(d1));
        System.out.println(d.getDayOfMonth()+" "+d.getMonth()+" "+d.getYear());
        System.out.println(d);
    }
}


