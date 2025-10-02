import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] monthNames = {
            "january", "february", "march", "april", "may", "june",
            "july", "august", "september", "october", "november", "december"
        };
        int[] daysInMonth = {31,28,31,30,31,30,31,31,30,31,30,31};

        while (true) {
            System.out.print("Enter month (name, abbreviation, or number): ");
            String monthInput = sc.next().trim().toLowerCase();
            int month = -1;

            try {
                int m = Integer.parseInt(monthInput);
                if (m >= 1 && m <= 12) {
                    month = m;
                }
            } catch (NumberFormatException e) {
                for (int i = 0; i < 12; i++) {
                    if (monthInput.equals(monthNames[i]) ||
                        monthInput.equals(monthNames[i].substring(0,3)) ||
                        monthInput.equals(monthNames[i].substring(0,1)) ||
                        monthInput.equals(monthNames[i].substring(0,3) + ".") ) {
                        month = i + 1;
                        break;
                    }
                }
            }

            if (month == -1) {
                System.out.println("Invalid month. Please try again.");
                continue;
            }

            System.out.print("Enter year (non-negative integer): ");
            String yearInput = sc.next().trim();
            int year;
            try {
                year = Integer.parseInt(yearInput);
                if (year < 0 || yearInput.length() != String.valueOf(year).length()) {
                    System.out.println("Invalid year. Please try again.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid year. Please try again.");
                continue;
            }

            int days = daysInMonth[month - 1];
            
            if (month == 2 && isLeapYear(year)) {
                days = 29;
            }

            System.out.println("Number of days in " + capitalize(monthNames[month - 1]) + " " + year + " is: " + days);
            break;
        }
        sc.close();
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static String capitalize(String str) {
        if (str.length() == 0) return str;
        return str.substring(0,1).toUpperCase() + str.substring(1);
    }
}
