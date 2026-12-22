import java.util.*;

public class TrainArrival {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();

        if (hour < 0 || hour > 23 ||
            minute < 0 || minute > 59 ||
            duration < 0) {

            System.out.println("Invalid Input");
            return;
        }

        // Convert departure time into minutes
        int totalMinutes = hour * 60 + minute;

        // Add travel duration
        totalMinutes += duration;

        // Calculate days ahead
        int daysAhead = totalMinutes / 1440;

        // Calculate remaining minutes
        int remaining = totalMinutes % 1440;

        // Convert back into hours and minutes
        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.printf(
            "Arrival Time: %02d:%02d (+%d day)",
            arrivalHour, arrivalMinute, daysAhead
        );

        sc.close();
    }
}

