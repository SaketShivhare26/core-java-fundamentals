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
        this.h = old.h;
        this.w = old.w;
        this.l = old.l;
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
