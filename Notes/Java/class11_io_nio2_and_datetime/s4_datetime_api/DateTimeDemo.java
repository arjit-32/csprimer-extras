package class11_io_nio2_and_datetime.s4_datetime_api;

import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 * DateTimeDemo — Demonstrates modern java.time LocalDate, LocalTime,
 * LocalDateTime, ZonedDateTime, Instant, Duration, and Period.
 */
public class DateTimeDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. Human-Centric Date & Time ===");
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.of(today, now);

        System.out.println("Today's Date       : " + today);
        System.out.println("Current Time       : " + now);
        System.out.println("Combined DateTime  : " + currentDateTime);

        // Date arithmetic (all methods return a NEW instance - immutable)
        LocalDate nextQuarter = today.plusMonths(3).plusDays(10);
        System.out.println("Date in 3 mo, 10 d : " + nextQuarter);

        System.out.println("\n=== 2. Machine Timeline (Instant) ===");
        Instant timestamp = Instant.now();
        System.out.println("UTC Machine Timestamp: " + timestamp);
        System.out.println("Epoch Millis         : " + timestamp.toEpochMilli());

        System.out.println("\n=== 3. Timezones (ZonedDateTime) ===");
        ZoneId tokyoZone = ZoneId.of("Asia/Tokyo");
        ZonedDateTime tokyoTime = ZonedDateTime.now(tokyoZone);
        System.out.println("Current time in Tokyo: " + tokyoTime);

        System.out.println("\n=== 4. Period vs Duration ===");
        // Period: Date-based (Years, Months, Days)
        LocalDate startDate = LocalDate.of(2026, 1, 1);
        Period periodUntilNow = Period.between(startDate, today);
        System.out.printf("Period elapsed in 2026: %d months, %d days%n", 
            periodUntilNow.getMonths(), periodUntilNow.getDays());

        // Duration: Time-based (Seconds, Millis, Nanos)
        LocalTime t1 = LocalTime.of(9, 0);
        LocalTime t2 = LocalTime.of(17, 30);
        Duration workDuration = Duration.between(t1, t2);
        System.out.printf("Work shift duration   : %d hours, %d minutes%n", 
            workDuration.toHours(), workDuration.toMinutesPart());

        System.out.println("\n=== 5. Thread-Safe Formatting & Parsing ===");
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy 'at' hh:mm a");
        String formattedDate = currentDateTime.format(customFormatter);
        System.out.println("Custom Formatted: " + formattedDate);
    }
}
