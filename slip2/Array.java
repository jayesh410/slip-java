import java.util.ArrayList;
import java.util.Scanner;
public class Array{
    public static void main ( String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.print("Enter how many number ");
        int n = scanner.nextInt();
        System.out.println("enter the number: ");
        for (int i=0; i<n;i++){
            numbers.add(scanner.nextInt());
        }
        System.out.println( "number in arraylist");
        for(int number : numbers){
            System.out.println(number);
        }
        scanner.close();
    }
}