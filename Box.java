// Inheritance

public class Box {
    double l;
    double h;
    double w;

    // No-argument Constructor
    Box() {
        this.h = -1;
        this.l = -1;
        this.w = -1;
    }

    // cube
      // Parameterized Constructor with 1 parameter
    Box(double side) {
        this.w = side;
        this.l = side;
        this.h = side;
    }

    // Perimeterized Constructor with 3 parameters
    Box(double l, double h, double w) {
        this.w = w;
        this.l = l;
        this.h = h;
    }

    // Copy Constructor
    Box(Box old) {
        this.h = h;
        this.w = w;
        this.l = l;
    }

    // Method 
    public void information() {
        System.out.println("Running the box");
    }

}

 class Main {
    public static void main(String[] args) {
        Box box = new Box();

        System.out.println(box.l + " " + box.h + " " + box.w);
    }
}