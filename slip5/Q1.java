package slip5;
import java.util.*;
class ZeroException extends Exception{
  ZeroException(String m){
    super(m);
  }
}
public class Q1 {
  public static void main(String[] a){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number :");
    int n = sc.nextInt();

   try {
     if(n==0){
      throw new ZeroException("Number is zero");
    }
    int fact = 1;
    for (int i = 1; i <=n; i++) {
      fact*=i;
    }

    System.out.println("Factorial of "+n+" is "+fact);
   } catch (ZeroException e) {
      System.out.println("Error : "+e.getMessage());
   }
  }
}
