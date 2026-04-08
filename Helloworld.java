import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class Helloworld {
    public static void main(String[] args) {
        // Create a date for January 26th
        LocalDate date = LocalDate.of(2024, Month.JANUARY, 30);
        
        System.out.println("===== Information about January 26th =====");
        System.out.println("Date: " + date);
        System.out.println("Day of Week: " + date.getDayOfWeek());
        System.out.println("Month: " + date.getMonth());
        System.out.println("Day of Month: " + date.getDayOfMonth());
        System.out.println("Year: " + date.getYear());
        System.out.println("Day of Year: " + date.getDayOfYear());
        System.out.println("Is Leap Year: " + date.isLeapYear());
        
        // Format date in different ways
        System.out.println("\n===== Different Date Formats =====");
        System.out.println("Standard Format: " + date.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println("Long Format: " + date.format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy")));
        System.out.println("Short Format: " + date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));
        
        System.out.println("\n===== Additional Info =====");
        System.out.println("Days until end of month: " + (date.lengthOfMonth() - date.getDayOfMonth()));
        System.out.println("Days since start of year: " + date.getDayOfYear());
    }
}
