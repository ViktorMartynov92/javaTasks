package MyTest;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;

public class DateTest {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("TODAY : " + today);
        System.out.println("____________________________________________");

        ZoneId timezone = ZoneId.of("Asia/Shanghai");
        LocalDate todayAsia = LocalDate.now(timezone);
        System.out.println("TODAY IN SHANGHAI : " + todayAsia);
        System.out.println("____________________________________________");

        LocalDate date = LocalDate.of(2025,8,27);
        System.out.println("TODAY DATE : " + date);
        System.out.println("____________________________________________");

        LocalDate dateDayNumber = LocalDate.ofYearDay(2025,239);
        System.out.println(dateDayNumber);
        System.out.println("____________________________________________");
    }

}
