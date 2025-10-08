package slip8;

import java.util.*;

// User-defined exception
class InvalidDateException extends Exception {
  public InvalidDateException(String message) {
    super(message);
  }
}

// Class MyDate
class MyDate {
  int day, month, year;

  // Method to accept date
  void acceptDate(int d, int m, int y) throws InvalidDateException {
    if (!isValidDate(d, m, y)) {
      throw new InvalidDateException("Invalid Date: " + d + "/" + m + "/" + y);
    }
    day = d;
    month = m;
    year = y;
  }

  // Method to display date
  void displayDate() {
    System.out.println("Date: " + day + "/" + month + "/" + year);
  }

  // Method to check valid date
  boolean isValidDate(int d, int m, int y) {
    // Check month range
    if (m < 1 || m > 12)
      return false;

    // Days in each month
    int[] daysInMonth = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

    // Leap year check
    if ((y % 400 == 0) || (y % 4 == 0 && y % 100 != 0)) {
      daysInMonth[1] = 29;
    }

    // Check day range
    return !(d < 1 || d > daysInMonth[m - 1]);
  }
}

// Main class
public class Q2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    MyDate date = new MyDate();

    try {
      System.out.print("Enter day: ");
      int d = sc.nextInt();
      System.out.print("Enter month: ");
      int m = sc.nextInt();
      System.out.print("Enter year: ");
      int y = sc.nextInt();

      date.acceptDate(d, m, y);
      date.displayDate();
    } catch (InvalidDateException e) {
      System.out.println(e.getMessage());
    } finally {
      sc.close();
    }

  }
}
