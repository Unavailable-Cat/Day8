
import java.time.LocalDateTime;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;

public class Task7 {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("Current Date and Time: " + currentDateTime.format(formatter));

        LocalDateTime deliveryTime = currentDateTime.plusMinutes(45);
        System.out.println("Expected Delivery Time (after 45 mins): " + deliveryTime.format(formatter));

        DayOfWeek dayOfWeek = currentDateTime.getDayOfWeek();
        System.out.println("Today's Day of the Week: " + dayOfWeek);
    }
}