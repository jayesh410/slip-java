import java.util.*;
public class Q1 {
    public static void main(String[] args){
        LinkedList<String> fruit = new LinkedList<String>();
        fruit.add("Apple");
        fruit.add("Banana");
        fruit.add("Guava");
        fruit.add("Orange");
        System.out.println(fruit);
        System.out.println("Frutes in reverse order :");
        int i;
        for( i = fruit.size()-1; i>=0; i--){
            System.out.println(fruit.get(i));
        }
    }
}
