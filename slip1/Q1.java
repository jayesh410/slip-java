// import java.util.Scanner;

// public class Multi {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
        
//         System.out.print("Enter a number: ");
//         int number = scanner.nextInt();
        
//         System.out.println("Multiplication Table of " + number + ":");
        
//         for (int i = 1; i <= 10; i++) {
//             System.out.println(number + " x " + i + " = " + (number * i));
//         }
        
//         scanner.close();
//     }
// }


import java.util.*;
import java.util.Scanner;;
public class Q1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a nuber");
        int number = sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(number + "x" +i+ "="+(number*i));
        }
    }
}