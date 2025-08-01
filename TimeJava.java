package labwork.java;

import java.time.*;

public class TimeJava {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("date: " + today);
        LocalTime timeNow = LocalTime.now();
        System.out.println("Current time: " + timeNow);
        ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("zone date and time:" + indiaTime);
        Instant instantNow = Instant.now();
        System.out.println("instant :" + instantNow);
        LocalTime start =LocalTime.of(9, 0);
        LocalTime end =LocalTime.of(10, 30);
        Duration duration = Duration.between(start, end);
        System.out.println("duration in mins:"+ duration.toMinutes());
        LocalDate birthDate = LocalDate.of(2006, 1 , 20);
        Period period = Period.between(birthDate, today);
        System.out.println("your age:"+period.getYears());
    }
}

