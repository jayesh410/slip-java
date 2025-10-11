class Mydate {
    int dd, mm, yy ;
    public Mydate(int dd, int mm, int yy){
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }
    public  void display() {
        System.out.println(this.dd + "," + this.mm + ", " + this.yy);
    }
}

public class Main {
    public static void main(String[] args){
        Mydate date = new Mydate(12,12 ,  2007);
        date.display();
    }
}