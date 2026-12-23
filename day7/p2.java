package JavaPrograms;

import java.time.*;

public class operator {
    public static void main(String[] args) {
    	
    	LocalTime t = LocalTime.now();
    	LocalTime t1 = LocalTime.of(10,45);
        System.out.println(t1);
        System.out.println(t1.plusHours(2));
        System.out.println(t1.minusHours(2));
    }
}


