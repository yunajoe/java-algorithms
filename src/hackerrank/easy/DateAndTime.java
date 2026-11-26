package hackerrank.easy;

import java.util.Calendar;

public class DateAndTime {
    public static String findDay(int month, int day, int year) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day);
        // DAY_OF_WEEK's return value => 1 ~ 7;
        int dayNum = cal.get(Calendar.DAY_OF_WEEK);
        String[] days = {"", "SUNDAY", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY"};
        return days[dayNum];
    }
}
