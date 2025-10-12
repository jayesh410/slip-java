import java.util.Arrays;

public class Q1 {
 public static void main(String[] args) {
        int[] arr = new int[3];
        
        // Accept 3 numbers from command line arguments
        for (int i = 0; i < 3; i++) {
            arr[i] = Integer.parseInt(args[i]);
        }

        // Sort the numbers
        Arrays.sort(arr);

        // Display sorted numbers
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
