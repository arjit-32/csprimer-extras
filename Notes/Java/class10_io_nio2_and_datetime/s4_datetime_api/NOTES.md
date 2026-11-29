# Modern Date & Time API (`java.time` - JSR 310)

## 1. Why the Legacy Date API Was Deprecated
Prior to Java 8, date handling was notorious for bugs:
1. **`java.util.Date` was Mutable**: Any method could alter a date instance, causing subtle state corruption.
2. **Weird Offsets**: Months were 0-indexed (`0 = January`), and years were offset by 1900!
3. **`SimpleDateFormat` Was NOT Thread-Safe**: Using a shared `SimpleDateFormat` across threads silently corrupted dates.

---

## 2. The Modern `java.time` Architecture

All classes in `java.time` are **immutable** and **100% thread-safe**:

| Class | Represents | Example |
| :--- | :--- | :--- |
| **`LocalDate`** | Date only (Year, Month, Day) | `2026-11-29` |
| **`LocalTime`** | Time only (Hour, Min, Sec, Nanos) | `18:30:00.123` |
| **`LocalDateTime`**| Date and Time combined | `2026-11-29T18:30:00` |
| **`ZonedDateTime`** | Date, Time, and Time Zone (`ZoneId`)| `2026-11-29T18:30+05:30[Asia/Kolkata]`|
| **`Instant`** | Machine timeline (UTC Epoch seconds) | `2026-11-29T13:00:00Z` |
| **`Period`** | Date-based distance (Years, Months, Days)| `Period.ofMonths(3)` |
| **`Duration`** | Time-based distance (Hours, Seconds, Nanos)| `Duration.ofMinutes(45)` |
| **`DateTimeFormatter`**| Thread-safe parser & formatter | `DateTimeFormatter.ISO_LOCAL_DATE` |
