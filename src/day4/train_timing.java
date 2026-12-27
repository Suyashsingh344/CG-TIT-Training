package day4;

public class train_timing {
    static void main() {

        int hour = 22;
        int minute = 45;
        int duration = 195;

        int total = (hour * 60) + minute + duration;

        int days = total / 1440;

        int remaining = total % 1440;

        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)",
                arrivalHour, arrivalMinute, days);
    }
}
