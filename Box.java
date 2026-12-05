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
    
    // Method to print
    public void show(){
        System.out.println("Length is: " + this.l + "\nWidth is: " + this.w + "\nHeight is: " + this.h);
    }

}

// Inherited Class
 class BoxWeight extends Box{
    double weight;

    public BoxWeight(){
        this.weight = -1;
    }

    public void show(){
        System.out.println("Weight is: " + this.weight);
    }
}


 class Main {
    public static void main(String[] args) {
        Box box1 = new Box();
        Box box2 = new Box(10.0);
        Box box3 = new Box(5.6, 2.4, 10.8);
        box1.show();
        System.out.println("==========================================");
        box2.show();
        System.out.println("==========================================");
        box3.show();
        System.out.println("==========================================");
        // System.out.println(box.l + " " + box.h + " " + box.w);
        System.out.println("==========================================");
        BoxWeight box4 = new BoxWeight();
        box4.show();


    }
}