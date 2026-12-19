package Day1;

public class NextDate {
    public static void main(String[] args) {

        int day = 28;
        int month = 2;
        int year = 2024;

        int days = 31;

        // Check leap year
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            if (month == 2) {
                days = 29;
            }
        }
        else if (month == 2) {
            days = 28;
        }

        // Check 30-day months
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        }

        // Calculate next date
        if (day < days) {
            day++;
        }
        else {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Tomorrow's Date: %02d-%02d-%d", day, month, year);
    }
}
