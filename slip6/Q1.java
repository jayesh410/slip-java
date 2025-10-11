import java.util.*;
public class Q1{
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of integers you want to input: ");
        int n = sc.nextInt();
        Set<Integer> number = new TreeSet<Integer>();
        System.out.println("enter a number from user");
        int i;
        for(i=0;i<n;i++){
            int num = sc.nextInt();
            number.add(num);
        }
        System.out.println("Sorted unique numbers: " + number);
        System.out.print("Enter a number to search for: ");
        int searchNum = sc.nextInt();
        if(number.contains(searchNum)){
             System.out.println(searchNum + " number is found search for: ");
        }else{
             System.out.println(searchNum + " number is not found search for: ");
        }
    } 
}