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


// import java.util.*;
// import java.util.Scanner;
// public class Q1{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a nuber");
//         int number = sc.nextInt();
//         for(int i=1;i<=10;i++){
//             System.out.println(number + "x" +i+ "="+(number*i));
//         }
//     }
// // }
// import java.util.ArrayList;
// import java.util.Scanner;
// public class Q1{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         ArrayList<Integer> numbers = new ArrayList<>();
//         System.out.println("ENter a number");
//         int n = sc.nextInt();
        
//         for(int i =1;i<=n;i++){
//             numbers.add(sc.nextInt());
//         }
//         System.out.println("number in arraylist");
//         for(int number:numbers){
//             System.out.println(number);
//         }
//     }
// }

// import java.util.Scanner;
// public class Q1{
//     public static void main(String[] ars){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter an number");
//         int n = sc.nextInt();
//         int[] numbers = new int[n];
//         System.out.println("the number of "+ n + "from user");
//          for(int i=0;i<n;i++){
//             numbers[i]=sc.nextInt();
//          }
//          int sum=0;

//          for(int i=0;i<n;i++){
//             sum+=numbers[i];
//          }
//          System.out.println(sum);
//     }
// }

// import java.util.Scanner;
// public class Q1 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("ENter a name");
//         String name = sc.nextLine();
//         String upercase = name.toUpperCase();
//         System.out.println("Hello, "+ upercase + ", nice to meet you!");
//     }
// }

// import java.util.Scanner;

// class ZeroException extends Exception{
//     ZeroException(String m){
//         super(m);
//     }
// }

// public class Q1 {

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a number");
//         int n = sc.nextInt();

//         try{
//             if (n==0){
//                 throw new ZeroException("numbers zero");
//             }
//             int fact=1;
//             for(int i=1;i<=n;i++){
//                 fact*=i;
//             }
//             System.out.println("factroil number is "+ fact);

//         }catch (ZeroException e){
//             System.out.println("error"+e.getMessage());
//         }
//     }
// }

// import java.util.Scanner;
// import java.util.Set;
// import java.util.TreeSet;
// public class Q1 {

//     public static void main(String[] arfs){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number");
//         int n = sc.nextInt();
//         Set<Integer> number = new TreeSet<Integer>();
//         System.out.println("Enter a number");
//         for(int i=0;i<n;i++){
//             int num = sc.nextInt();
//             number.add(num);
//         }System.out.println("sorted ung number" + number);
//         System.out.println("enter  a number :: ");
//         int searchNum = sc.nextInt();
//         if (number.contains(searchNum)){
//             System.out.println("fount "+searchNum);
//         }else{
//             System.out.println("NOt fount");
//         }
//     }

// }

// import java.util.Hashtable;
// public class Q1 {

//     public static void main(String[] arfs){
//         Hashtable<String, Integer> sc = new Hashtable<String, Integer>();
//         sc.put("Arun", 200000);
//         sc.put("Rashmika", 250000);
//         sc.put("Varun", 180000);
//         sc.put("Sneha", 300000);

//         System.out.println("employ table" + sc);
//     }
// }

// import java.util.*;
// public class Q1 {

//     public static void main(String[] a){
//         if(a.length == 0){
//             System.out.println("please enter an argument");
//             return;
//         }
//         int n= Integer.parseInt(a[0]);
//         int rev = 0;
//         while(n>0){
//             int digit = n %10;
//             rev = rev * 10 + digit;
//             n /= 10;
//         }
//         System.out.println("Reversed number"+rev);
//     }
// }


// import java.io.*;
// public class Q1 {

//     public static void main(String[] arg) throws IOException{
//         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//         System.out.print("Enter a number : ");
//         int num = Integer.parseInt(br.readLine());
//         int sum=0;
//         for(int i=1;i<num;i++){
//             if (num%i==0){
//                 sum +=i;
//             }
//         }
//         if(sum == num && num !=0){
//             System.out.println(num + "   a perfect number");
//         }else{
//            System.out.println(num+ "is not perfect number");
//         }
//     }
// }


// import java.util.*;
// public class Q1 {

//     public static void main (String[] arg){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number");
//         int nu =  sc.nextInt();
//         boolean isPrime = true;
//         if(nu <=1){
//             isPrime = false;
//         }else{
//             for(int i=2; i< nu; i++){
//                 if (nu%i==0){
//                     isPrime =false;
//                     break;
//                 }
//             }
//         }
//         if(isPrime){
//             System.out.println(nu + "is prime number");
//         }else{
//             System.out.println(nu + " is not prime number");
//         }
//     }
// }

// class mydate{
//     int dd, mm, yy;
//     public mydate(int dd, int mm, int yy){
//         this.dd=dd;
//         this.mm=mm;
//         this.yy=yy;
//     }
//     public void display(){
//         System.out.println(this.dd + "," + this.mm + "," +this.yy);
//     }
// }
// public class Q1{
//     public static void main(String[] args){
//         mydate date = new mydate(12, 20, 2007);
//         date.display();
//     }

// }
// import java.util.Iterator;
// import java.util.LinkedList;
// public class Q1{
//     public static void main (String[] args){
//         LinkedList<String> sc = new LinkedList<>();
//         sc.add("Apple");
//         sc.add("Banana");
//         sc.add("Guava");
//         sc.add("Orange");
//         System.out.println("fruits in linkedlist");
//         Iterator<String> itr = sc.iterator();
//         while (itr.hasNext()) {
//             System.out.println(itr.next());
//         }
//     }
// }
// import java.util.Iterator;
// import java.util.LinkedList;
// import java.util.ListIterator;

// public class Q1 {
//     public static void main(String[] args) {
//         LinkedList<String> sc = new LinkedList<>();
//         sc.add("Apple");
//         sc.add("Banana");
//         sc.add("Guava");
//         sc.add("Orange");

//         System.out.println("Fruits in LinkedList: " + sc);
//         
//         // System.out.println("\nFruits in reverse order:");
//         // ListIterator<String> it = sc.listIterator(sc.size());
//         // while (it.hasPrevious()) {
//         //     System.out.println(it.previous());
//         // }
//     }
// }


// public class Q1{
//     public static void main(String[] a){
//         if(a.length == 0){
//             System.out.println("Please provide a number using ommand line");
//             return;
//         }
//         int num = Integer.parseInt(a[0]);
//         System.out.println("factor of "+ num+ "are :");
//         for(int i=1;i<=num;i++){
//             if (num%i==0){
//                 System.out.println(i);
//             }
//         }
//     }
// }
// import java.io.FileReader;

// import java.io.*;
// public class Q1 {

//     public static void main(String[] args){
//         String filepath = "abc.txt";
//         try {
//             BufferedReader filreader = new BufferedReader(new FileReader(filepath));
//             String line;
//             while ((line = filreader.readLine()) !=null) {
//                 System.out.println(line.toUpperCase());
//             }
//             filreader.close();

//         }catch(IOException e){
//             System.out.println("error");
//         }
//     }
// }

// import java.util.Arrays;

// public class Q1 {
//     public static void main(String[] args) {
//         int[] arr = new int[3];
//         for (int i = 0; i < 3; i++) arr[i] = Integer.parseInt(args[i]);
//         Arrays.sort(arr);
//         for (int num : arr) System.out.print(num + " ");
//     }
// }

// import java.util.*;

// class ZeroException extends Exception{
//     ZeroException(String m){
//     super(m);
//     }
// }
// public class Q1{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a number ");
//         int n = sc.nextInt();
//         try {
//             if(n==0){
//                 throw new ZeroException("Number is zero");
//             }else{
//                 int fact=1;
//                 for(int i=1;i<=n;i++){
//                     fact*=i;
//                 }
//                 System.out.println(fact);
//             }
//         }catch(ZeroException e){
//             System.out.println("error" + e.getMessage());
//         }
//         }
// }
import java.util.Scanner;
import java.util.*;
public class Q1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> numbers = new TreeSet<Integer>();
        System.out.println("enter a number");
        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            numbers.add(num);
        }System.out.println("sorted uniquwe number sorted " + numbers);
        int search = sc.nextInt();
        if (numbers.contains(search)){
            System.out.println("number found " + search);
        }else{
            System.out.println("not found " + search);
        }       
    }
}

