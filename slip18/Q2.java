import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.Buffer;
import java.util.*;

public class Q2 {
    public static void main(String[] args){
        String filepath = "abc.txt";
        try{
            BufferedReader reader = new BufferedReader(new FileReader(filepath));
            String line;
            while ((line = reader.readLine()) !=null) {
                System.out.println(line.toUpperCase());
            }
            reader.close();
        }catch(IOException e){
            System.out.println("error");
        }
    }
}
