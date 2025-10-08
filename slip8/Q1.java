package slip8;

public class Q1 {
  public static void main(String[] a) {
    if (a.length == 0) {
      System.out.println("Please enter an arg");
      return;
    }
    int n = Integer.parseInt(a[0]);
    int rev = 0;
    while (n > 0) {
      int digit = n % 10;
      rev = rev * 10 + digit;
      n /= 10;
    }
    System.out.println("Revesed number " + rev);
  }
}
