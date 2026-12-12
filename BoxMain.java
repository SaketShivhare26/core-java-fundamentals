public class BoxMain {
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
