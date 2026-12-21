import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    private static final String[] MONTHS = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final String[] DAYS = {
            "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
    };

    private static boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    private static int daysInMonth(int m, int y) {
        switch (m) {
            case 2:
                return isLeapYear(y) ? 29 : 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }

    // Helper to validate any given day, month, and year
    private static boolean isValid(int d, int m, int y) {
        if (y < 1 || m < 1 || m > 12 || d < 1) {
            return false;
        }
        return d <= daysInMonth(m, y);
    }

    // 1. Validates the current Date object
    public boolean isValidDate() {
        return isValid(this.day, this.month, this.year);
    }

    // 2. Updates attributes only if the new date is valid
    public void updateDate(int d, int m, int y) {
        if (isValid(d, m, y)) {
            this.day = d;
            this.month = m;
            this.year = y;
        } else {
            System.out.println("Invalid date update ignored: " + d + "/" + m + "/" + y);
        }
    }

    public String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid Date";
        }
        int[] t = {0, 3, 2, 5, 0, 3, 5, 1, 4, 6, 2, 4};
        int y = this.year;
        if (this.month < 3) {
            y -= 1;
        }
        int dayIndex = (y + y / 4 - y / 100 + y / 400 + t[this.month - 1] + this.day) % 7;
        return DAYS[dayIndex];
    }

    private int toTotalDays() {
        int y = this.year - 1;
        int totalDays = y * 365 + y / 4 - y / 100 + y / 400;

        for (int m = 1; m < this.month; m++) {
            totalDays += daysInMonth(m, this.year);
        }
        totalDays += this.day;
        return totalDays;
    }

    public int calculateDifference(Date otherDate) {
        return Math.abs(this.toTotalDays() - otherDate.toTotalDays());
    }

    public void printDate() {
        if (isValidDate()) {
            System.out.println(MONTHS[this.month] + " " + this.day + ", " + this.year);
        } else {
            System.out.println("Invalid Date");
        }
    }

    // 6. Compares two Date objects for ascending sorting (Year -> Month -> Day)
    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }
        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }
        return Integer.compare(this.day, other.day);
    }
}

public class Task11 {
    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date d3 = new Date(29, 2, 2023);
        System.out.println("d1 valid? " + d1.isValidDate());
        System.out.println("d2 valid? " + d2.isValidDate());
        System.out.println("d3 valid? " + d3.isValidDate());

        System.out.print("\nd1 formatted: ");
        d1.printDate();
        System.out.println("d1 day of week: " + d1.getDayOfWeek());

        System.out.println("\nUpdating d3...");
        d3.updateDate(31, 4, 2023);
        d3.updateDate(15, 5, 2022);
        System.out.print("d3 after update: ");
        d3.printDate();

        System.out.println("\nDays between d1 and d2: " + d1.calculateDifference(d2));

        List<Date> dateList = new ArrayList<>();
        dateList.add(d1);
        dateList.add(d2);
        dateList.add(d3);

        Collections.sort(dateList);
        System.out.println("\nSorted Dates:");
        for (Date d : dateList) {
            d.printDate();
        }
    }
}
