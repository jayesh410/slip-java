
public class Q1 {
    public static void main(String[] args){
        if(args.length ==0 ){
            System.out.println("please provied a number of comand-line .");
            return;
        }
        int num = Integer.parseInt(args[0]);
        System.out.println("Factors of"+ num + "are:");
        for(int i= 1; i<=num;i++){
            if (num%i==0){
                System.out.println(i);
            }
        }
    }
    
}