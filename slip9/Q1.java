package slip9;

import java.io.*;

public class Q1 {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    System.out.print("Enter a number: ");
    int num = Integer.parseInt(br.readLine());
    int sum = 0;

    // Find factors and calculate sum
    for (int i = 1; i <= num / 2; i++) {
      if (num % i == 0) {
        sum += i;
      }
    }

    if (sum == num) {
      System.out.println(num + " is a Perfect Number.");
    } else {
      System.out.println(num + " is NOT a Perfect Number.");
    }
  }
}
