import java.io.*;
public class Q1 {

    public static void main(String[] arg) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter a number : ");
        int num = Integer.parseInt(br.readLine());
        int sum=0;
        for(int i=1;i<num;i++){
            if (num%i==0){
                sum +=i;
            }
        }
        if(sum == num && num !=0){
            System.out.println(num + "   a perfect number");
        }else{
           System.out.println(num+ "is not perfect number");
        }
    }
}