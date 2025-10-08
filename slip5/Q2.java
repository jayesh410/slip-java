package slip5;

class Point {
  int x, y;

  Point() {
    System.out.println("Default contructor called");
    this.x = 0;
    this.y = 0;
  }

  Point(int x, int y) {
    System.out.println("parmeterize contructor");
    this.x = x;
    this.y = y;
  }

  public void display() {
    System.out.println("X = " + this.x);
    System.out.println("Y = " + this.y);
  }
}

class ColorPoint extends Point {
  String color;

  ColorPoint() {
    super();
    this.color = "red";
  }

  ColorPoint(int x, int y, String color) {
    super(x, y);
    this.color = color;
  }

  public void display() {
    System.out.println("X = " + this.x);
    System.out.println("Y = " + this.y);
    System.out.println("Color = " + this.color);
  }
}

public class Q2 {

  public static void main(String[] arun) {
    Point p1 = new Point();

    p1.display();
    Point p2 = new Point(2, 5);

    p2.display();
  }
}
